package com.example.umsa.mapper;

import com.example.umsa.dto.UserResponse;
import com.example.umsa.entity.User;

public class UserMapper {

    public static UserResponse userToResponse(User user){
        UserResponse response = new UserResponse();
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());
        response.setFirstName(user.getFirstName());
        response.setFirstName(user.getLastName());
        return response;
    }
}
