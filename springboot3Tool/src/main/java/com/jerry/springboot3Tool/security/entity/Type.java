package com.jerry.springboot3Tool.security.entity;

import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "type")
@Data
public class Type {
	@Id
	@Column(name = "id")
	private Integer id;
	@Column(name = "name")
	private String name;
	@Column(name = "is_show")
	private Integer is_show;
	@OneToMany(mappedBy = "type")
	private Set<Product> products;
	@Column(name = "sort")
	private Integer sort;
}
