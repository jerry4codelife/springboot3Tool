package com.jerry.springboot3Tool.security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jerry.springboot3Tool.security.repo.RoleRepo;

@Service
public class RoleSerivce {
	@Autowired
	private RoleRepo roleRepo;

}
