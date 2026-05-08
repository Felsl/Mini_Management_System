
package com.VTI.minimanagement.application.usecases.voucherusage;

import com.VTI.minimanagement.domain.entity.voucher;
import com.VTI.minimanagement.domain.entity.voucherusage;
import com.VTI.minimanagement.domain.repository.IVoucherRepository;
import com.VTI.minimanagement.domain.repository.IVoucherUsageRepository;
import com.VTI.minimanagement.domain.services.VoucherUsageDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UseVoucherUsecase {

    private final IVoucherRepository voucherRepository;
    private final IVoucherUsageRepository voucherUsageRepository;
    private final VoucherUsageDomainService voucherUsageDomainService;

    @Transactional
    public voucherusage execute(Integer userId, Integer voucherId) {
        // 1. Tìm voucher
        voucher v = voucherRepository.findById(voucherId)
                .orElseThrow(() -> new IllegalArgumentException("Voucher not found"));

        // 2. Validate domain rules
        voucherUsageDomainService.validateVoucherUsable(v);

        // 3. Giảm quantity
        voucher updated = new voucher(
                v.getId(),
                v.getCode(),
                v.getDiscountPercent(),
                v.getQuantity() - 1,
                v.getExpiredDate(),
                v.getStatus(),
                v.getCreatedAt()
        );
        voucherRepository.save(updated);

        // 4. Lưu lịch sử
        voucherusage usage = new voucherusage(userId, voucherId);
        return voucherUsageRepository.save(usage);
    }
}