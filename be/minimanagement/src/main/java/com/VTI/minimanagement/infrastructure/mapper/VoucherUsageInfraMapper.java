package com.VTI.minimanagement.infrastructure.mapper;

import com.VTI.minimanagement.domain.entity.voucherusage;
import com.VTI.minimanagement.infrastructure.entity.voucherusagesDBEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface VoucherUsageInfraMapper {

    default voucherusage toDomain(voucherusagesDBEntity entity) {
        if (entity == null) return null;
        // ✅ Dùng constructor đầy đủ để giữ id và usedAt
        return new voucherusage(
                entity.getId(),
                entity.getUserId(),
                entity.getVoucherId(),
                entity.getUsedAt()
        );
    }

    default voucherusagesDBEntity toDBEntity(voucherusage domain) {
        if (domain == null) return null;
        voucherusagesDBEntity entity = new voucherusagesDBEntity();
        entity.setId(domain.getId());           // null khi tạo mới → JPA tự generate
        entity.setUserId(domain.getUserId());
        entity.setVoucherId(domain.getVoucherId());
        entity.setUsedAt(domain.getUsedAt());   // null → @CreationTimestamp tự set
        return entity;
    }
}