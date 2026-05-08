package com.VTI.minimanagement.interfaces.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class VoucherRequest {

    @NotBlank(message = "Code is required")
    @Size(max = 50, message = "Code must not exceed 50 characters")
    private String code;

    @NotNull(message = "Discount percent is required")
    @Min(1) @Max(100)
    private Integer discountPercent;

    @NotNull(message = "Quantity is required")
    @Min(1)
    private Integer quantity;

    @NotNull(message = "Expired date is required")
    @Future(message = "Expired date must be in the future")
    private LocalDateTime expiredDate;

    private String status = "ACTIVE";
}