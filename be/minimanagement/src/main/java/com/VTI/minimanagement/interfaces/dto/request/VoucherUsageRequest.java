package com.VTI.minimanagement.interfaces.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VoucherUsageRequest {

    @NotNull(message = "userId is required")
    private Integer userId;

    @NotNull(message = "voucherId is required")
    private Integer voucherId;
}