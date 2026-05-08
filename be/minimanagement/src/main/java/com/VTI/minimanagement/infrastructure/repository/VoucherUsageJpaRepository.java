package com.VTI.minimanagement.infrastructure.repository;

import com.VTI.minimanagement.infrastructure.entity.voucherusagesDBEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoucherUsageJpaRepository extends JpaRepository<voucherusagesDBEntity, Integer> {
}