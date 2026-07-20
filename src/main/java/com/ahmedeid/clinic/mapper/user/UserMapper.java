package com.ahmedeid.clinic.mapper.user;

import com.ahmedeid.clinic.dto.lookup.LookupResponse;
import com.ahmedeid.clinic.entities.user.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    default LookupResponse getLookup(User user) {
        return LookupResponse
                .builder()
                .id(user.getId())
                .name(user.getFullName())
                .build();
    }
}
