package com.jerry.springboot3Tool.security.response;


import lombok.Data;

@Data
public class MemberAndRoleResponse {
	// Member 資訊
	private Integer memberId;
	private String username;
	// Role 資訊
	private Integer roleId;
	private String roleName;
	
	public MemberAndRoleResponse(Integer memberId, String username, Integer roleId, String roleName) {
	    this.memberId = memberId;
	    this.username = username;
	    this.roleId = roleId;
	    this.roleName = roleName;
	}
}
