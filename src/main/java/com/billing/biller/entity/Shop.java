package com.billing.biller.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
		name="shops",
		uniqueConstraints= {
				@UniqueConstraint(columnNames="email"),
				@UniqueConstraint(columnNames="prefix_code")
		}
	)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Shop {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="shop_name",nullable=false,length=100)
	private String shopName;
	
	@Column(name="owner_name",nullable=false,length=100)
	private String ownerName;
	
	
	@Column(nullable=false, unique=true,length=150)
	private String email;
	
	@Column(nullable=false)
	private String password;
	
	
	@Column(name="prefix_code",nullable=false,unique = true,length=6)
	private String prefixCode;
	
	@Column(name="created_at",nullable = false,updatable = false)
	private LocalDateTime createdAt;
	
	@PrePersist
	public void onCreate()
	{
		this.createdAt=LocalDateTime.now();
	}
	
	
	
	
	
	
}
