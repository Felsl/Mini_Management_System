
package com.VTI.minimanagement.application.usecases.voucherusage;

import com.VTI.minimanagement.domain.entity.voucherusage;
import com.VTI.minimanagement.domain.repository.IVoucherUsageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetAllVoucherUsageUsecase {

    private final IVoucherUsageRepository iVoucherUsageRepository;

    public List<voucherusage> execute() {
        return iVoucherUsageRepository.findAll();
    }
}