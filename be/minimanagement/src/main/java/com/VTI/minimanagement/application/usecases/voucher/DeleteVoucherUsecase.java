package com.VTI.minimanagement.application.usecases.voucher;

import com.VTI.minimanagement.domain.repository.IVoucherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class DeleteVoucherUsecase {

    private final IVoucherRepository voucherRepository;

    public void execute(Integer id) {
        if (!voucherRepository.findById(id).isPresent()) {
            throw new IllegalArgumentException("ko tìm thấy mã voucher: " + id);
        }
        voucherRepository.deleteById(id);
    }
}