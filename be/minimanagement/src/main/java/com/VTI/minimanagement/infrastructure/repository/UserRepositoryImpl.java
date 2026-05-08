package com.VTI.minimanagement.infrastructure.repository;

import com.VTI.minimanagement.domain.entity.user;
import com.VTI.minimanagement.infrastructure.entity.usersDBEntity;
import com.VTI.minimanagement.domain.repository.IUserReopsitory;
import com.VTI.minimanagement.infrastructure.mapper.UserInfraMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class UserRepositoryImpl implements IUserReopsitory {
    private final JpaUserRepository jpaUserRepository;
    private final UserInfraMapper userInfraMapper;

    @Override
    public user save(user user) {
        usersDBEntity db = userInfraMapper.toDBEntity(user);
        usersDBEntity saved = jpaUserRepository.save(db);
        user domain = userInfraMapper.toDomainEntity(saved);
        return domain;
    }

    @Override
    public boolean existedEmail(String email) {
        return false;
    }

    @Override
    public List<user> findAll() {
        List<usersDBEntity> entities = jpaUserRepository.findAll();   // Lấy từ DB
        return entities.stream()
                .map(userInfraMapper::toDomainEntity)
                .toList();
    }
}
