package com.VTI.minimanagement.interfaces.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class VoucherResponse {
    private Integer id;
    private String code;
    private Integer discountPercent;
    private Integer quantity;
    private LocalDateTime expiredDate;
    private String status;
    private LocalDateTime createdAt;
}