package com.billing.biller.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.billing.biller.dto.request.CreateBillRequest;
import com.billing.biller.dto.response.BillResponse;
import com.billing.biller.entity.Shop;
import com.billing.biller.service.BillService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/bills")
@RequiredArgsConstructor
public class BillController {
	
	private final BillService billService;
	
	@PostMapping
	public ResponseEntity<BillResponse> createBill(@AuthenticationPrincipal Shop shop ,  @Valid @RequestBody CreateBillRequest request)
	{

		BillResponse response = billService.createBill(shop.getId(), request);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

}
