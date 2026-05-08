package com.VTI.minimanagement.domain.entity;

import java.time.LocalDateTime;

public class user {
    private  Integer id;
    private  String fullname;
    private String email;
    private  String phone;
    private LocalDateTime created_at;

    //for db
    public user(Integer id, String fullname, String email, String phone, LocalDateTime created_at) {
        this.id = id;
        this.fullname = fullname;
        this.email = email;
        this.phone = phone;
        this.created_at = created_at;
    }
    // for new create
    public user(String fullname, String email, String phone) {
        this.fullname = fullname;
        this.email = email;
        this.phone = phone;
        this.created_at = LocalDateTime.now();
    }



    public Integer getId() {
        return id;
    }

    public String getFullname() {
        return fullname;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public LocalDateTime getCreated_at() {
        return created_at;
    }
}
