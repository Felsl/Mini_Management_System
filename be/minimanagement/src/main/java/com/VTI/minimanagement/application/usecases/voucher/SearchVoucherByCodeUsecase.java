package com.VTI.minimanagement.application.usecases.voucher;

import com.VTI.minimanagement.domain.entity.voucher;
import com.VTI.minimanagement.domain.repository.IVoucherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SearchVoucherByCodeUsecase {

    private final IVoucherRepository voucherRepository;

    public Optional<voucher> execute(String code) {
        return voucherRepository.findByCode(code);
    }
}