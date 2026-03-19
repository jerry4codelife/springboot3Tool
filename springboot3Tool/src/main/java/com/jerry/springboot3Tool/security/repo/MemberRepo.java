package com.jerry.springboot3Tool.security.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jerry.springboot3Tool.security.entity.Member;
@Repository
public interface MemberRepo extends JpaRepository<Member, Integer>{
	Optional<Member> findByEmail(String email);
	
	Optional<Member> findByUsername(String username);
}
