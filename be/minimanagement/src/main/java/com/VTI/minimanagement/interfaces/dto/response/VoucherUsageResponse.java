
package com.VTI.minimanagement.interfaces.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class VoucherUsageResponse {
    private Integer id;
    private Integer userId;
    private Integer voucherId;
    private LocalDateTime usedAt;
}