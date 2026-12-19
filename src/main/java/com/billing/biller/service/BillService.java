package com.billing.biller.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.billing.biller.dto.request.BillItemRequest;
import com.billing.biller.dto.request.CreateBillRequest;
import com.billing.biller.dto.response.BillItemResponse;
import com.billing.biller.dto.response.BillResponse;
import com.billing.biller.entity.Bill;
import com.billing.biller.entity.BillItem;
import com.billing.biller.entity.Shop;
import com.billing.biller.enums.BillStatus;
import com.billing.biller.repository.BillRepository;
import com.billing.biller.repository.ShopRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.ZoneId;


@Service
@RequiredArgsConstructor
public class BillService {
	
	private final BillRepository billRepository;
	private final ShopRepository shopRepository;
	private final BillNumberService billNumberService;
	
	private BigDecimal calculateSubtotal(List<BillItemRequest> items) {

	    return items.stream()
	            .map(this::calculateLineTotal)
	            .reduce(BigDecimal.ZERO, BigDecimal::add)
	            .setScale(2, RoundingMode.HALF_UP);
	}
	
	private BigDecimal calculateLineTotal(BillItemRequest item)
	{
		BigDecimal unitPrice = item.getUnitPrice()
				.setScale(2,RoundingMode.HALF_UP);
		
		return unitPrice
				.multiply(BigDecimal.valueOf(item.getQuantity()))
				.setScale(2,RoundingMode.HALF_UP);
	}
	
	private BigDecimal calculateTax(BigDecimal subtotal , BigDecimal taxRate)
	{
		return subtotal.multiply(taxRate).divide(BigDecimal.valueOf(100),2,RoundingMode.HALF_UP);
	}
	
	private BigDecimal calculateTotal(BigDecimal subtotal, BigDecimal taxAmount , BigDecimal discount)
	{
		BigDecimal total = subtotal.add(taxAmount).subtract(discount);
		
		if(total.compareTo(BigDecimal.ZERO)<0)
		{
			throw new IllegalArgumentException("Discount cannot exceed subtotal plus tax");
		}
		
		return total.setScale(2,RoundingMode.HALF_UP);
	}
	
	@Transactional
	public BillResponse createBill(Long shopId , CreateBillRequest request)
	{
		// 1Generate unique bill number
		
		String billNumber = billNumberService.generateBillNumber(shopId);
		
		//2 Get shop reference
		
		Shop shop = shopRepository.getReferenceById(shopId);
		
		//3 Calculate subtotal
		
		BigDecimal subtotal = calculateSubtotal(request.getItems());
		
		// 4. Calculate tax 
		
		BigDecimal taxAmount = calculateTax(subtotal, request.getTaxRate());
		
		// 5 Calculate discount and final amount
		
		BigDecimal discount = request.getDiscount().setScale(2,RoundingMode.HALF_UP);
		
		BigDecimal totalAmount = calculateTotal(subtotal, taxAmount, discount);
		
		// 6. Create Bill Entity
		
		Bill bill = Bill.builder()
		        .billNumber(billNumber)
		        .customerName(request.getCustomerName().trim())
		        .customerEmail(request.getCustomerEmail() == null
		                ? null
		                : request.getCustomerEmail().trim().toLowerCase())
		        .purchasedDate(LocalDate.now(ZoneId.of("Asia/Kolkata")))
		        .subtotal(subtotal)
		        .taxRate(request.getTaxRate())
		        .taxAmount(taxAmount)
		        .discount(discount)
		        .totalAmount(totalAmount)
		        .status(BillStatus.ISSUED)
		        .shop(shop)
		        .billItems(new ArrayList<>())
		        .build();
		
		// 7 . Create Bill Item ENtites
		
		for(BillItemRequest itemRequest : request.getItems())
		{
			BigDecimal unitprice = itemRequest.getUnitPrice()
					.setScale(2, RoundingMode.HALF_UP);
			
			BigDecimal lineTotal = calculateLineTotal(itemRequest);
			
			BillItem billItem = BillItem.builder()
					.productName(itemRequest.getProductName())
					.quantity(itemRequest.getQuantity())
					.unitPrice(unitprice)
					.lineTotal(lineTotal)
					.bill(bill)
					.build();
			
			bill.getBillItems().add(billItem);
		}
		
		// 8. save bill and its items
		
		Bill savedBill = billRepository.save(bill);
		
		// 9 conver entity to response
		
		return mapToResponse(savedBill);
	}
	
	private BillResponse mapToResponse(Bill bill)
	{
		List<BillItemResponse> itemResponse = bill.getBillItems().stream()
				.map(item->BillItemResponse.builder()
						.id(item.getId())
						.productName(item.getProductName())
						.quantity(item.getQuantity())
						.unitPrice(item.getUnitPrice())
						.lineTotal(item.getLineTotal())
						.build()).toList();
		
		return BillResponse.builder()
				.id(bill.getId())
				.billNumber(bill.getBillNumber())
				.customerName(bill.getCustomerName())
				.customerEmail(bill.getCustomerEmail())
				.purchasedDate(bill.getPurchasedDate())
				.createdAt(bill.getCreatedAt())
				.subtotal(bill.getSubtotal())
				.taxRate(bill.getTaxRate())
				.taxAmount(bill.getTaxAmount())
				.discount(bill.getDiscount())
				.totalAmount(bill.getTotalAmount())
				.status(bill.getStatus())
				.items(itemResponse)
				.build();
	}
	
	
}
