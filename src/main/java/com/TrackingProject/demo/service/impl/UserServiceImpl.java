package com.TrackingProject.demo.service.impl;

import com.TrackingProject.demo.dto.UserDTO;
import com.TrackingProject.demo.dto.UserResponseDTO;
import com.TrackingProject.demo.entity.User;
import com.TrackingProject.demo.mapper.UserMapper;
import com.TrackingProject.demo.repository.UserRepository;
import com.TrackingProject.demo.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public UserResponseDTO postAnUser(UserDTO userDTO) {

        User entity = userMapper.toEntity(userDTO);

        User save = userRepository.save(entity);

        UserResponseDTO userDTO1 = userMapper.toUserDTO(save);

        return userDTO1;
    }
}
