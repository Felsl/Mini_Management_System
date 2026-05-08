package com.VTI.minimanagement.infrastructure.mapper;

import com.VTI.minimanagement.domain.entity.user;
import org.mapstruct.Mapper;
import com.VTI.minimanagement.infrastructure.entity.usersDBEntity;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")   // ← Quan trọng nhất
public interface UserInfraMapper {
    usersDBEntity toDBEntity(user domainEntity);

    default user toDomainEntity(usersDBEntity dbEntity){
        if(dbEntity == null)
        {return null;    }
        return new user(dbEntity.getId(),dbEntity.getFullname(),dbEntity.getEmail(),dbEntity.getPhone(),dbEntity.getCreated_at());
    }
}
