package com.VTI.minimanagement.infrastructure.repository;

import com.VTI.minimanagement.infrastructure.entity.usersDBEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaUserRepository extends JpaRepository<usersDBEntity,Integer> {
    @Override
    List<usersDBEntity> findAll();
}
