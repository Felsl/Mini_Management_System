package com.VTI.minimanagement.application.usecases.voucher;

import com.VTI.minimanagement.domain.entity.voucher;
import com.VTI.minimanagement.domain.repository.IVoucherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetAllVoucherUsecase {

    private final IVoucherRepository voucherRepository;

    public List<voucher> execute() {
        return voucherRepository.findAll();
    }
}