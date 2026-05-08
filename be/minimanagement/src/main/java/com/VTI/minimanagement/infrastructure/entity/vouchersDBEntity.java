package com.VTI.minimanagement.infrastructure.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "vouchers")
@Getter
@Setter
public class vouchersDBEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "code",unique = true,length = 50)
    private String code;

    @Column(name = "discount_percent",nullable = false)
    private Integer discount_percent;

    @Column(name = "quantity",nullable = false)
    private Integer quantity;

    @Column(name = "expired_date",nullable = false)
    private LocalDateTime expired_date;

    @Column(name = "status",length = 20)
    private String status;

    @Column(name = "created_at")
    @CreationTimestamp
    private LocalDateTime created_at;



}
