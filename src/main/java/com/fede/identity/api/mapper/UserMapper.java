package com.fede.identity.api.mapper;

import com.fede.identity.api.domain.user.User;
import com.fede.identity.api.dto.UserResponse;

public class UserMapper {

    private UserMapper(){}

    public static UserResponse toResponse(User user){
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.isActive(),
                user.getCreatedAt()
        );
    }
}
