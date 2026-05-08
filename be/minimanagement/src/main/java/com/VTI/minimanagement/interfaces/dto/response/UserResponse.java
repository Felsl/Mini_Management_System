package com.VTI.minimanagement.interfaces.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class UserResponse {
    private  Integer id;
    private  String fullname;
    private String email;
    private  String phone;
    private LocalDateTime created_at;
}
