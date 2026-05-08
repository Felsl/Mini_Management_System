package com.VTI.minimanagement.application.usecases.user;

import com.VTI.minimanagement.domain.entity.user;
import com.VTI.minimanagement.domain.repository.IUserReopsitory;
import com.VTI.minimanagement.domain.services.UserDomainService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;



@Service
@RequiredArgsConstructor
@Transactional
public class CreateUserUsecase {
    private final IUserReopsitory iUserReopsitory;
    private final UserDomainService userDomainService;
    public user execute( String fullname,
                         String email,
                         String phone
                         ){
        if (fullname == null || fullname.trim().isEmpty()) {
            throw new IllegalArgumentException("Fullname cannot be empty");
        }

        user newUser = new user(fullname.trim(), email, phone);

        user created = userDomainService.create(newUser);

        return iUserReopsitory.save(created);
    }

}
