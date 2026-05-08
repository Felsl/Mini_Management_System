package com.VTI.minimanagement.application.usecases.voucher;

import com.VTI.minimanagement.domain.entity.voucher;
import com.VTI.minimanagement.domain.repository.IVoucherRepository;
import com.VTI.minimanagement.domain.services.VoucherDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class UpdateVoucherUsecase {

    private final IVoucherRepository voucherRepository;
    private final VoucherDomainService voucherDomainService;

    public voucher execute(Integer id, String code, Integer discountPercent,
                           Integer quantity, LocalDateTime expiredDate, String status) {

        Optional<voucher> existingOpt = voucherRepository.findById(id);
        if (existingOpt.isEmpty()) {
            throw new IllegalArgumentException("ko tìm thấy mã voucher: " + id);
        }

        voucher existing = existingOpt.get();
        if (!existing.getCode().equals(code) && voucherRepository.existsByCode(code)) {
            throw new IllegalArgumentException("Mã Voucher đã tồn tại");
        }
        voucher updatedVoucher = new voucher(
                id,
                code,
                discountPercent,
                quantity,
                expiredDate,
                status,
                existing.getCreatedAt()
        );

        voucherDomainService.validateCreate(updatedVoucher);

        return voucherRepository.save(updatedVoucher);
    }
}