package com.VTI.minimanagement.domain.repository;


import com.VTI.minimanagement.domain.entity.user;

import java.util.List;

public interface IUserReopsitory {
    user save(user user);
    boolean existedEmail(String email);
    List<user> findAll();
}
