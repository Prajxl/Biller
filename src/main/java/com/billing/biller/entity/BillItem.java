package com.billing.biller.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="bill_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BillItem {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="product_name",nullable=false,length=150)
	private String productName;
	
	@Column(nullable=false)
	private Integer quantity;
	
	@Column(name="unit_price",nullable=false,precision=12,scale=2)
	private BigDecimal unitPrice;
	
	@Column(name="line_total",nullable=false,precision=12,scale=2)
	private BigDecimal lineTotal;
	
	// many bill items belong to one bill
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="bill_id",nullable=false)
	private Bill bill;

}
