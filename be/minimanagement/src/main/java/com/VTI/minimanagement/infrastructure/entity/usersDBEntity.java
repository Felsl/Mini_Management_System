package com.VTI.minimanagement.infrastructure.entity;



import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter
@Setter
public class usersDBEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Integer id;

    @Column(name = "full_name", length = 100)
    private  String fullname;
    @Column(name = "email" ,unique = true,length = 100)
    private String email;

    @Column(name = "phone" ,nullable = true,length = 20)
    private  String phone;

    @Column(name = "created_at", updatable = false)
    @CreationTimestamp
    private LocalDateTime created_at;

}
