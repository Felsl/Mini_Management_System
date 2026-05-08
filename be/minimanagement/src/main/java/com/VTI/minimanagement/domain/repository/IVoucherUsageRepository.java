package com.VTI.minimanagement.domain.repository;

import com.VTI.minimanagement.domain.entity.voucherusage;

import java.util.List;

public interface IVoucherUsageRepository {
    voucherusage save(voucherusage usage);
    List<voucherusage> findAll();
}
