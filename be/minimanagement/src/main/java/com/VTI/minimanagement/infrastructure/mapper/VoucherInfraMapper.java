package com.VTI.minimanagement.infrastructure.mapper;

import com.VTI.minimanagement.domain.entity.voucher;
import com.VTI.minimanagement.infrastructure.entity.vouchersDBEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface VoucherInfraMapper {

    @Mapping(source = "discountPercent", target = "discount_percent")
    @Mapping(source = "expiredDate", target = "expired_date")
    @Mapping(source = "createdAt",target = "created_at")
    vouchersDBEntity toDBEntity(voucher domain);

    @Mapping(source = "discount_percent", target = "discountPercent")
    @Mapping(source = "expired_date", target = "expiredDate")
    default voucher toDomain(vouchersDBEntity entity){
        if (entity != null){
            return new voucher(entity.getId(),entity.getCode(),entity.getDiscount_percent(),entity.getQuantity(),entity.getExpired_date(),entity.getStatus(),entity.getCreated_at());
        };
        return null;
    };
}