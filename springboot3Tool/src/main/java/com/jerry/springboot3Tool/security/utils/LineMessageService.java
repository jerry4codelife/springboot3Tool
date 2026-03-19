package com.jerry.springboot3Tool.security.utils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class LineMessageService {
	 @Value("${line.channel-access-token}")
	 private String channelAccessToken;
	 
	 private static final String LINE_PUSH_API =
	            "https://api.line.me/v2/bot/message/push";

	 private final RestTemplate restTemplate = new RestTemplate();
	 public void sendMessage(String userId, String message) {

	        // Header
	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.APPLICATION_JSON);
	        headers.setBearerAuth(channelAccessToken);
	        
	        
	        // Body
	        Map<String, Object> body = new HashMap<>();
	        body.put("to", userId);

	        Map<String, String> textMessage = new HashMap<>();
	        textMessage.put("type", "text");
	        textMessage.put("text", message);

	        body.put("messages", List.of(textMessage));

	        HttpEntity<Map<String, Object>> request =
	                new HttpEntity<>(body, headers);

	        ResponseEntity<String> response =
	                restTemplate.postForEntity(
	                        LINE_PUSH_API,
	                        request,
	                        String.class
	                );

	        if (!response.getStatusCode().is2xxSuccessful()) {
	            throw new RuntimeException(
	                    "LINE 推播失敗：" + response.getBody()
	            );
	        }
	    }
}
