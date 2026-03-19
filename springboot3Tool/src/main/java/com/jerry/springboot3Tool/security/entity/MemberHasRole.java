package com.jerry.springboot3Tool.security.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "member_has_role")
@Data
public class MemberHasRole {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "member_has_role_id")
	//流水號
	private Integer memberHasRoleId;
	@Column(name = "member_id")
	private Integer memberId;
	@Column(name = "role_id")
	private Integer roleId;
}
