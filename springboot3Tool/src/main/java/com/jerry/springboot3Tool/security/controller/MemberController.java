package com.jerry.springboot3Tool.security.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jerry.springboot3Tool.security.dto.MemberDto;
import com.jerry.springboot3Tool.security.entity.Member;
import com.jerry.springboot3Tool.security.service.MemberService;

@RestController
public class MemberController {
	@Autowired
	private MemberService memberService;
	@Autowired
	private PasswordEncoder passwordEncoder;

	@PostMapping("/register")
	public Member register(@RequestBody MemberDto memberDto) {
		//參數檢查帳號是否有重複(略)
		
		//hash原始密碼
		String hashedPassword = passwordEncoder.encode(memberDto.getPassword());
		memberDto.setPassword(hashedPassword);
		System.out.println("memberDto:: " + memberDto);
		//新增一筆user數據
		Integer userId = memberService.createMember(memberDto);
		return memberService.findById(userId);
	}
}
