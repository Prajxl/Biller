package com.billing.biller.dto.response;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShopResponse {
	
	private Long id;
	private String shopName;
	private String ownerName;
	private String email;
	private String prefixCode;
	private LocalDateTime createdAt;
}
