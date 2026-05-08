package com.VTI.minimanagement.interfaces.mapper;

import com.VTI.minimanagement.domain.entity.voucher;
import com.VTI.minimanagement.interfaces.dto.request.VoucherRequest;
import com.VTI.minimanagement.interfaces.dto.response.VoucherResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface VoucherWebMapper {

    @Mapping(source = "discountPercent", target = "discountPercent")
    @Mapping(source = "expiredDate", target = "expiredDate")
    VoucherResponse toResponse(voucher voucher);
}