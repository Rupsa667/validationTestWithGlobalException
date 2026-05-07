package com.example.converter;

import com.example.dto.UserDto;
import com.example.entity.User;

public class UserConvereter {
    public static UserDto entityToDto(User user) {
        return new UserDto(
                user.getId(),
                user.getFirstName(),
               user.getLastName(),
                user.getEmail()
        );
    }

    public static User dtoToEntity(UserDto userdto) {
        return new User(
                userdto.getId(),
                userdto.getFirstName(),
                userdto.getLastName(),
                userdto.getEmail()
        );
    }
}
