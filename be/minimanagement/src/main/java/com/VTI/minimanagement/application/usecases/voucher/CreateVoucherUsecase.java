package com.VTI.minimanagement.application.usecases.voucher;

import com.VTI.minimanagement.domain.entity.voucher;
import com.VTI.minimanagement.domain.repository.IVoucherRepository;
import com.VTI.minimanagement.domain.services.VoucherDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional
public class CreateVoucherUsecase {

    private final IVoucherRepository voucherRepository;
    private final VoucherDomainService voucherDomainService;

    public voucher execute(String code, Integer discountPercent, Integer quantity,
                           LocalDateTime expiredDate, String status) {

        voucher newVoucher = new voucher(code, discountPercent, quantity, expiredDate, status);

        voucherDomainService.validateCreate(newVoucher);

        if (voucherRepository.existsByCode(code)) {
            throw new IllegalArgumentException("Mã Voucher đã tồn tại");
        }

        return voucherRepository.save(newVoucher);
    }
}