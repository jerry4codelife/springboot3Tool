package com.jerry.springboot3Tool.security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jerry.springboot3Tool.security.repo.MemberHasRoleRepo;

@Service
public class MemberHasRoleService {
	@Autowired
	public MemberHasRoleRepo memberHasRoleRepo;
}
