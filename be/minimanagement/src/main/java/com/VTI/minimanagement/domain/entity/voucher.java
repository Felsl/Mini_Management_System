package com.VTI.minimanagement.domain.entity;

import java.time.LocalDateTime;

public class voucher {
    private Integer id;
    private String code;
    private Integer discountPercent;
    private Integer quantity;
    private LocalDateTime expiredDate;
    private String status;
    private LocalDateTime createdAt;

    public voucher(String code, Integer discountPercent, Integer quantity,
                   LocalDateTime expiredDate, String status) {
        this.code = code;
        this.discountPercent = discountPercent;
        this.quantity = quantity;
        this.expiredDate = expiredDate;
        this.status = status;
        this.createdAt = LocalDateTime.now();
    }

    public voucher(Integer id, String code, Integer discountPercent, Integer quantity,
                   LocalDateTime expiredDate, String status, LocalDateTime createdAt) {
        this.id = id;
        this.code = code;
        this.discountPercent = discountPercent;
        this.quantity = quantity;
        this.expiredDate = expiredDate;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Integer getId() { return id; }
    public String getCode() { return code; }
    public Integer getDiscountPercent() { return discountPercent; }
    public Integer getQuantity() { return quantity; }
    public LocalDateTime getExpiredDate() { return expiredDate; }
    public String getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}