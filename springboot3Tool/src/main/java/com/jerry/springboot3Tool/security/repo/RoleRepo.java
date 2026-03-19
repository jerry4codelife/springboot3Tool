package com.jerry.springboot3Tool.security.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jerry.springboot3Tool.security.entity.Role;

@Repository
public interface RoleRepo extends JpaRepository<Role, Integer>{

}
