package com.VTI.minimanagement.infrastructure.repository;

import com.VTI.minimanagement.domain.entity.voucherusage;
import com.VTI.minimanagement.domain.repository.IVoucherUsageRepository;
import com.VTI.minimanagement.infrastructure.mapper.VoucherUsageInfraMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class VoucherUsageRepositoryImpl implements IVoucherUsageRepository {

    private final VoucherUsageJpaRepository jpaRepository;
    private final VoucherUsageInfraMapper mapper;

    @Override
    public voucherusage save(voucherusage usage) {
        return mapper.toDomain(jpaRepository.save(mapper.toDBEntity(usage)));
    }

    @Override
    public List<voucherusage> findAll() {
        return jpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .toList();
    }
}