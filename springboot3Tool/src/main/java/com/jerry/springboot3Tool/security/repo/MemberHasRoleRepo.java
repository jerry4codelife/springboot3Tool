package com.jerry.springboot3Tool.security.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jerry.springboot3Tool.security.entity.MemberHasRole;

@Repository
public interface MemberHasRoleRepo extends JpaRepository<MemberHasRole, Integer> {
	List<MemberHasRole> findByMemberId(Integer memberId);
}
