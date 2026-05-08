package com.VTI.minimanagement.infrastructure.repository;

import com.VTI.minimanagement.infrastructure.entity.vouchersDBEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JpaVoucherRepository extends JpaRepository<vouchersDBEntity, Integer> {
    Optional<vouchersDBEntity> findByCode(String code);
    boolean existsByCode(String code);
}