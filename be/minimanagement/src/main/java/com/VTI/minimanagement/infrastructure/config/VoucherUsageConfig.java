package com.VTI.minimanagement.infrastructure.config;
import com.VTI.minimanagement.domain.services.VoucherUsageDomainService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class VoucherUsageConfig {

    @Bean
    public VoucherUsageDomainService voucherUsageDomainService() {
        return new VoucherUsageDomainService();
    }
}