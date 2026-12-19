package com.billing.biller.dto.request;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ShopRegistrationRequest {
	@NotBlank(message = "Shop name is required")
	@Size(max=100,message = "Shop name cannot exceed 100 character")
	private String shopName;
	
	@NotBlank(message = "Owner name is required")
	@Size(max=100,message="Owner name cannot exceed 100 characters")
	private String ownerName;
	
	@NotBlank(message = "Email is Required")
	@Email(message = "Enter a valid email address")
	@Size(max = 150)
	private String email;
	
	@NotBlank(message = "Password is required")
	@Size(min = 8,max = 72,message = "Passowrd must contain 8 to 72 characters")
	private String password;
	
	@NotBlank(message = "Prefix Code is Required")
	@Pattern(
			regexp= "^[A-Z0-9]{2,6}$",
			message = "Prefix code must contain 2 to 6 Uppercase letters or digits")
	private String prefixCode;
}
