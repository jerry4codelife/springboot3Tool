package com.jerry.springboot3Tool.security.entity;

import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "Member")
@Data
public class Member {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer memberId;
	@Column(name = "username")
	private String username;
	@Column(name = "password")
	private String password;
	@Column(name = "email")
	private String email;
	@Column(name = "image")
	private String image;
	@Column(name = "age")
	private Integer age;
	@ManyToMany
	@JoinTable(name = "memberHasRole", // 连接表的名称
			joinColumns = @JoinColumn(name = "member_id"), // Member 表的外键
			inverseJoinColumns = @JoinColumn(name = "role_id") // Role 表的外键
	)
	private Set<Role> roles;

}
