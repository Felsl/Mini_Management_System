package com.VTI.minimanagement.domain.entity;

import java.time.LocalDateTime;

public class voucherusage {
    private Integer id;
    private Integer userId;
    private Integer voucherId;
    private LocalDateTime usedAt;

    public voucherusage(Integer userId, Integer voucherId) {
        this.userId = userId;
        this.voucherId = voucherId;
        this.usedAt = LocalDateTime.now();
    }

    public voucherusage(Integer id, Integer userId, Integer voucherId, LocalDateTime usedAt) {
        this.id = id;
        this.userId = userId;
        this.voucherId = voucherId;
        this.usedAt = usedAt;
    }

    public Integer getId()           { return id; }
    public Integer getUserId()       { return userId; }
    public Integer getVoucherId()    { return voucherId; }
    public LocalDateTime getUsedAt() { return usedAt; }
}
