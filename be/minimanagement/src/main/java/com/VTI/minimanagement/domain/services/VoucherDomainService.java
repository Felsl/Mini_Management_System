package com.VTI.minimanagement.domain.services;

import com.VTI.minimanagement.domain.entity.voucher;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;


public class VoucherDomainService {

    public void validateCreate(voucher voucher) {
        if (voucher.getCode() == null || voucher.getCode().trim().isEmpty()) {
            throw new IllegalArgumentException("Code is required");
        }
        if (voucher.getDiscountPercent() == null ||
                voucher.getDiscountPercent() < 1 || voucher.getDiscountPercent() > 100) {
            throw new IllegalArgumentException("Discount percent must be between 1 and 100");
        }
        if (voucher.getQuantity() == null || voucher.getQuantity() <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }
        if (voucher.getExpiredDate() == null ||
                voucher.getExpiredDate().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Expired date must be in the future");
        }
    }
}