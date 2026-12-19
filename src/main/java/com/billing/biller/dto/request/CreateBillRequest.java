package com.billing.biller.dto.request;

import java.math.BigDecimal;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateBillRequest {

    @NotBlank(message = "Customer name is required")
    @Size(max = 100)
    private String customerName;

    @Email(message = "Enter a valid customer email")
    @Size(max = 150)
    private String customerEmail;

    @NotNull(message = "Tax percentage is required")
    @DecimalMin(value = "0.00", message = "Tax cannot be negative")
    @DecimalMax(value = "100.00", message = "Tax cannot exceed 100%")
    private BigDecimal taxRate;

    @NotNull(message = "Discount is required")
    @DecimalMin(value = "0.00", message = "Discount cannot be negative")
    private BigDecimal discount;

    @NotEmpty(message = "At least one bill item is required")
    @Valid
    private List<BillItemRequest> items;
}
