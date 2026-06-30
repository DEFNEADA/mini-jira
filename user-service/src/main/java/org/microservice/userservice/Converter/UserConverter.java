package org.microservice.userservice.Converter;

import org.microservice.userservice.DTO.UserDto;
import org.microservice.userservice.Model.User;

public class UserConverter {

    public static UserDto toDto(User user) {
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        return dto;
    }

    public static User toEntity(UserDto dto) {
        User newUser = new User();
        newUser.setId(dto.getId());
        newUser.setName(dto.getName());
        newUser.setEmail(dto.getEmail());
        return newUser;
    }
}

