
package com.VTI.minimanagement.interfaces.mapper;

import com.VTI.minimanagement.domain.entity.voucherusage;
import com.VTI.minimanagement.interfaces.dto.response.VoucherUsageResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface VoucherUsageWebMapper {
    VoucherUsageResponse toResponse(voucherusage domain);
}