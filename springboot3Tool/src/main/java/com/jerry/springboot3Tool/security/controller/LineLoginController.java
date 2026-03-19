package com.jerry.springboot3Tool.security.controller;

import java.io.IOException;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/line")
public class LineLoginController {

    @Value("${line.login.channel-id}")
    private String channelId;

    @Value("${line.login.channel-secret}")
    private String channelSecret;

    @Value("${line.login.redirect-uri}")
    private String redirectUri;

    private final WebClient webClient = WebClient.create();

    /**
     * ① 導向 LINE 登入頁
     */
    @GetMapping("/login")
    public void login(HttpServletResponse response) throws IOException {

        String url =
                "https://access.line.me/oauth2/v2.1/authorize" +
                "?response_type=code" +
                "&client_id=" + channelId +
                "&redirect_uri=" + redirectUri +
                "&state=123456" +
                "&scope=profile%20openid%20email";

        response.sendRedirect(url);
    }

    /**
     * ② LINE callback
     * @throws IOException 
     */
    @GetMapping("/callback")
    public void callback(@RequestParam String code, HttpServletResponse response) throws IOException {

        // 用 code 換 token
        @SuppressWarnings("unchecked")
		Map<String, String> tokenResponse =
                webClient.post()
                        .uri("https://api.line.me/oauth2/v2.1/token")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .bodyValue(
                                "grant_type=authorization_code" +
                                "&code=" + code +
                                "&redirect_uri=" + redirectUri +
                                "&client_id=" + channelId +
                                "&client_secret=" + channelSecret
                        )
                        .retrieve()
                        .bodyToMono(Map.class)
                        .block();
        //登入後取得access_token
        String accessToken = tokenResponse.get("access_token");

        // 取得使用者資料 包含 line login userId, displayName, pictureUrl
        Map<String, Object> profile =
                webClient.get()
                        .uri("https://api.line.me/v2/profile")
                        .header("Authorization", "Bearer " + accessToken)
                        .retrieve()
                        .bodyToMono(Map.class)
                        .block();
        System.out.println("profile: " + profile);
        
        String lineLoginUserId = (String) profile.get("userId");
        // 2. 產生綁定 token
        String bindToken = UUID.randomUUID().toString();
        
        // 3. 存 DB
        //lineUserService.save(lineLoginUserId, bindToken);
        
        //4.導向加入官方帳號
        String addFriendUrl = "https://line.me/R/ti/p/@845upfyb?bind=" + bindToken;
        
        response.sendRedirect(addFriendUrl);
    }
}

