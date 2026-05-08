
package com.VTI.minimanagement.domain.services;

import com.VTI.minimanagement.domain.entity.voucher;
import java.time.LocalDateTime;

public class VoucherUsageDomainService {

    public void validateVoucherUsable(voucher v) {
        if (!"ACTIVE".equalsIgnoreCase(v.getStatus())) {
            throw new IllegalStateException("Voucher is INACTIVE");
        }
        if (v.getExpiredDate() != null && v.getExpiredDate().isBefore(LocalDateTime.now())) {
            throw new IllegalStateException("Voucher expired");
        }
        if (v.getQuantity() <= 0) {
            throw new IllegalStateException("Voucher out of stock");
        }
    }
}