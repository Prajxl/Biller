package com.billing.biller.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.billing.biller.enums.BillStatus;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class BillResponse {

    private Long id;
    private String billNumber;

    private String customerName;
    private String customerEmail;

    private LocalDate purchasedDate;
    private LocalDateTime createdAt;

    private BigDecimal subtotal;
    private BigDecimal taxRate;
    private BigDecimal taxAmount;
    private BigDecimal discount;
    private BigDecimal totalAmount;

    private BillStatus status;

    private List<BillItemResponse> items;
}

