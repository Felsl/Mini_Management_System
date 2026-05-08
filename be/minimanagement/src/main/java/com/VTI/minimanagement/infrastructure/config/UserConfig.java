package com.VTI.minimanagement.infrastructure.config;


import com.VTI.minimanagement.domain.repository.IUserReopsitory;
import com.VTI.minimanagement.domain.services.UserDomainService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UserConfig {
    @Bean
    public UserDomainService userDomainService(IUserReopsitory iUserReopsitory){
        return new UserDomainService(iUserReopsitory);
    }
}
