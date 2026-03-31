package com.TrackingProject.demo.mapper;

import com.TrackingProject.demo.dto.UserDTO;
import com.TrackingProject.demo.dto.UserResponseDTO;
import com.TrackingProject.demo.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(UserDTO userDTO){

        if (userDTO == null){
            return null;
        }

        return User.builder()
                .name(userDTO.getName())
                .email(userDTO.getEmail())
                .password(userDTO.getPassword())
                .consent(userDTO.isConsent())
                .build();
    }

    public UserResponseDTO toUserDTO(User user){
        if (user == null){
            return null;
        }

        return UserResponseDTO.builder()
                .name(user.getName())
                .email(user.getEmail())
                .consent(user.getConsent())
                .createdAt(user.getCreatedAt())
                .build();

    }

}
