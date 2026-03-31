package com.TrackingProject.demo.service;

import com.TrackingProject.demo.dto.UserDTO;
import com.TrackingProject.demo.dto.UserResponseDTO;

public interface UserService {
    UserResponseDTO postAnUser(UserDTO userDTO);
}
