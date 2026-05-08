package com.VTI.minimanagement.interfaces.dto.request;

import lombok.Data;
import  jakarta.validation.constraints.*;
import java.time.LocalDateTime;


@Data
public class UserRequest {

    @NotBlank(message = "Fullname is required")
    private  String fullname;

    @NotBlank(message = "email is required")
    private String email;
    private  String phone;
}
