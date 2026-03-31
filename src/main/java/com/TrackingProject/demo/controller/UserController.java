package com.TrackingProject.demo.controller;

import com.TrackingProject.demo.dto.UserDTO;
import com.TrackingProject.demo.dto.UserResponseDTO;
import com.TrackingProject.demo.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> postAnUser(@RequestBody UserDTO userDTO){
        return ResponseEntity.ok(userService.postAnUser(userDTO));
    }
}
