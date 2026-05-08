package com.VTI.minimanagement.application.usecases.user;

import com.VTI.minimanagement.domain.entity.user;
import com.VTI.minimanagement.domain.repository.IUserReopsitory;
import com.VTI.minimanagement.domain.services.UserDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetAllUserUsecase {
    private final IUserReopsitory iUserReopsitory;
    private final UserDomainService userDomainService;

    public List<user> execute(){return userDomainService.findAll();}
}
