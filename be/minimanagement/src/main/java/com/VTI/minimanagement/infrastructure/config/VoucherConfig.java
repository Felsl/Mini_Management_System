package com.VTI.minimanagement.infrastructure.config;

import com.VTI.minimanagement.domain.repository.IVoucherRepository;
import com.VTI.minimanagement.domain.services.VoucherDomainService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class VoucherConfig {

    @Bean
    public VoucherDomainService voucherDomainService(IVoucherRepository iVoucherRepository) {
        return new VoucherDomainService();
    }
}