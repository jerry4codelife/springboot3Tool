package com.jerry.springboot3Tool.security.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/line")
public class WebhookController {
	
	@PostMapping("/webhook")
	public void webhook(@RequestBody Map<String, Object> payload) {
		System.out.println("payload: " + payload);
	    List<Map<String, Object>> events =
	        (List<Map<String, Object>>) payload.get("events");

	    for (Map<String, Object> event : events) {

	        String type = (String) event.get("type");

	        if ("follow".equals(type)) {

	            Map<String, Object> source =
	                (Map<String, Object>) event.get("source");

	            String messageUserId =
	                (String) source.get("userId");
	            System.out.println("messageUserId: " + messageUserId);

	            // 此時你「只知道他加好友」
	            // 尚不知道他是誰
	        }
	    }
	}
	@GetMapping("/line/bind")
	public String bind(
	        @RequestParam String token,
	        @RequestParam String userId
	) {
//	    lineUserService.bind(token, userId);
		System.out.println("token: " + token);
		System.out.println("userId: " + userId);
	    return "綁定成功";
	}
}
