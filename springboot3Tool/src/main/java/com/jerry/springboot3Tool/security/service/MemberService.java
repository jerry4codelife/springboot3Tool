package com.jerry.springboot3Tool.security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jerry.springboot3Tool.security.dto.MemberDto;
import com.jerry.springboot3Tool.security.entity.Member;
import com.jerry.springboot3Tool.security.repo.MemberRepo;

@Service
public class MemberService {
	@Autowired
	private MemberRepo memberRepo;

	public Member findByEmail(String email) {
		return memberRepo.findByEmail(email).orElseThrow(() -> new RuntimeException("查無此用戶資訊"));
	}

	public Member findById(Integer id) {
		return memberRepo.findById(id).orElseThrow(() -> new RuntimeException("查無此用戶編號"));
	}

	public Integer createMember(MemberDto memberDto) {
		Member member = memberDtoConvertToEntity(memberDto);
		System.out.println("userEntity2:: " + member);
		Member test = memberRepo.save(member);
		System.out.println("會員編號為:: " + test.getMemberId());
		return test.getMemberId();
	}

	public Member memberDtoConvertToEntity(MemberDto memberDto) {
		Member member = new Member();
		member.setUsername(memberDto.getUsername());
		member.setEmail(memberDto.getEmail());
		member.setPassword(memberDto.getPassword());
		System.out.println("userEntity1:: " + member);
		return member;
	}
	@Transactional
	public void testMemberRoles(String username) {
		System.out.println("進入service");
		memberRepo.findByUsername(username).ifPresent(member->{
			System.out.println("member: " + member + "\n role" + member.getRoles());
		});
	}
}
