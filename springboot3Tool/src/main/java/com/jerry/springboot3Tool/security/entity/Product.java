package com.jerry.springboot3Tool.security.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "product")
@Data
public class Product {
	@Id
	@Column(name = "id")
	private Integer id;

	@Column(name = "title")
	private String title;

	@Column(name = "clicks")
	private Integer clicks;

	@Column(name = "create_date")
	private String createDate;

	@Column(name = "is_featured")
	private Integer isFeatured;

	@ManyToOne
	@JoinColumn(name = "type_id")
	private Type type;

	@Column(name = "price")
	private Integer price;
}
