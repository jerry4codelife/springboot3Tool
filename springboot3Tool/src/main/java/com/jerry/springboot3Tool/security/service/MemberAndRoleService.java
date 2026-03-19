package com.jerry.springboot3Tool.security.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jerry.springboot3Tool.security.response.MemberAndRoleResponse;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;


@Service
public class MemberAndRoleService {
	@PersistenceContext
	private EntityManager entityManager;
	
	@Transactional
	public List<MemberAndRoleResponse> getRoleByMemberId(Integer memberId) {
		String jpql = """
				SELECT NEW com.jerry.springboot3Tool.security.response.MemberAndRoleResponse(m.memberId, m.username, r.roleId, r.roleName)
				FROM Member m 
				JOIN MemberHasRole mr ON m.memberId = mr.memberId 
				JOIN Role r ON mr.roleId = r.roleId 
				WHERE m.memberId = :memberId 
				""";
		TypedQuery<MemberAndRoleResponse> typeQuery = entityManager.createQuery(jpql, MemberAndRoleResponse.class);
		typeQuery.setParameter("memberId", memberId);
		List<MemberAndRoleResponse> lists = typeQuery.getResultList();
		return lists;
	}
}
