package com.VTI.minimanagement.domain.repository;

import com.VTI.minimanagement.domain.entity.voucher;

import java.util.List;
import java.util.Optional;

public interface IVoucherRepository {
    voucher save(voucher voucher);
    List<voucher> findAll();
    Optional<voucher> findById(Integer id);
    Optional<voucher> findByCode(String code);
    boolean existsByCode(String code);
    void deleteById(Integer id);
}