package com.VTI.minimanagement.interfaces.mapper;

import com.VTI.minimanagement.domain.entity.user;
import com.VTI.minimanagement.interfaces.dto.response.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.LocalDateTime;

@Mapper(componentModel = "spring")
public interface UserWebmapper {
    @Mapping(source = "id", target = "id")
    @Mapping(source = "fullname", target = "fullname")
    @Mapping(source = "email", target = "email")
    @Mapping(source = "phone", target = "phone")
    @Mapping(source = "created_at", target = "created_at")

    UserResponse toResponse(user userdomain);
}
