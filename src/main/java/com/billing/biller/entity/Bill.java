package com.billing.biller.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.billing.biller.enums.BillStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="bills",
       uniqueConstraints = {
    		   @UniqueConstraint(columnNames = "bill_number")
       })

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Bill {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="bill_number",nullable = false, unique = true, length=30)
	private String billNumber;
	
	@Column(name="customer_name",nullable = false,length=100)
	private String customerName;
	@Column(name="customer_email",length=150)
	private String customerEmail;
	@Column(name="purchased_date",nullable=false)
	private LocalDate purchasedDate;
	
	@Column(nullable = false,precision = 12,scale=2)
	private BigDecimal subtotal;
	
	@Column(name="tax_amount" , nullable = false,precision = 12,scale=2)
	private BigDecimal taxAmount;
	
	@Column(nullable = false,precision = 12,scale=2)
	private BigDecimal discount;
	
	@Column(name="total_amount",nullable = false,updatable = false)
	private BigDecimal totalAmount;
	
	@Column(name="created_at",nullable = false,updatable = false)
	private LocalDateTime createdAt;
	
	@Column(name = "tax_rate", nullable = false, precision = 5, scale = 2)
	private BigDecimal taxRate;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false,length=20)
	private BillStatus status;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="shop_id",nullable = false)
	private Shop shop;
	
	@PrePersist
	public void onCreate()
	{
		this.createdAt=LocalDateTime.now();
		if(this.status==null)
		{
			this.status=BillStatus.ISSUED;
		}
	}
	
	@OneToMany(mappedBy = "bill" , cascade = CascadeType.ALL , orphanRemoval = true)
	@Builder.Default
	private List<BillItem> billItems = new ArrayList<BillItem>();
}
