package com.jerry.springboot3Tool.security.dto;

import lombok.Data;

@Data
//前端註冊傳輸物件
public class MemberDto {
	private String username;
	private String email;
	private String password;
}
