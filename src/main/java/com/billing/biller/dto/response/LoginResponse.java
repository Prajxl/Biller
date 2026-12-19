package com.billing.biller.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponse {
	
	private String token;
	private String tokenType;
	
	private Long shopId;
	private String shopName;
	private String email;
}
