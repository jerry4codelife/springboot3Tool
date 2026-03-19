package com.jerry.springboot3Tool.security.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.jerry.springboot3Tool.security.entity.Member;
import com.jerry.springboot3Tool.security.response.MemberAndRoleResponse;

@Component
public class MyUserDetailService implements UserDetailsService {

	@Autowired
	public MemberService memberService;
	@Autowired
	public MemberAndRoleService memberAndRoleService;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Member member = memberService.findByEmail(username);

		String userMail = member.getEmail();
		String userPassword = member.getPassword();
		System.out.println("memberId :: " + member.getMemberId());
		System.out.println("Start");
		// 權限部分
		List<MemberAndRoleResponse> roleList = memberAndRoleService.getRoleByMemberId(member.getMemberId());
		System.out.println("End");
		System.out.println(roleList);
		List<GrantedAuthority> authorities = convertToAuthorities(roleList);
//		List<GrantedAuthority> authorities = new ArrayList<GrantedAuthority>();
		//轉換成 spring security 指定的 User格式
		return new User(userMail, userPassword, authorities);	
	}
	private List<GrantedAuthority> convertToAuthorities(List<MemberAndRoleResponse> roleList){
		List<GrantedAuthority> authorities = new ArrayList<>();
		for(MemberAndRoleResponse m:roleList) {
			authorities.add(new SimpleGrantedAuthority(m.getRoleName()));
		}
		return authorities;
	}

}
