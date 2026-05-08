package com.VTI.minimanagement.infrastructure.repository;

import com.VTI.minimanagement.domain.entity.voucher;
import com.VTI.minimanagement.domain.repository.IVoucherRepository;
import com.VTI.minimanagement.infrastructure.entity.vouchersDBEntity;
import com.VTI.minimanagement.infrastructure.mapper.VoucherInfraMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class VoucherRepositoryImpl implements IVoucherRepository {

    private final JpaVoucherRepository jpaVoucherRepository;
    private final VoucherInfraMapper mapper;

    @Override
    public voucher save(voucher voucher) {
        vouchersDBEntity entity = mapper.toDBEntity(voucher);
        vouchersDBEntity saved = jpaVoucherRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public List<voucher> findAll() {
        return jpaVoucherRepository.findAll().stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public Optional<voucher> findById(Integer id) {
        return jpaVoucherRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Optional<voucher> findByCode(String code) {
        return jpaVoucherRepository.findByCode(code).map(mapper::toDomain);
    }

    @Override
    public boolean existsByCode(String code) {
        return jpaVoucherRepository.existsByCode(code);
    }

    @Override
    public void deleteById(Integer id) {
        jpaVoucherRepository.deleteById(id);
    }
}