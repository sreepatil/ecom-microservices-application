package com.ecom.ecom_application.controller;

import com.ecom.ecom_application.dto.request.UserRequestDTO;
import com.ecom.ecom_application.dto.response.UserResponseDTO;
import com.ecom.ecom_application.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class UserController {

    private final UserService userService;

    @GetMapping("/users")
    public ResponseEntity<List<UserResponseDTO>> fetchAllUser(){
        List<UserResponseDTO> responseDTOS = userService.fetchAllUser();

        return ResponseEntity.status(200).body(responseDTOS);
    }

    @PostMapping("/users")
    public ResponseEntity<String> createUser(@RequestBody UserRequestDTO requestDTO){
        userService.createUser(requestDTO);
        return ResponseEntity.status(201).body("User Created successful");
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<String> updateUser(@PathVariable Long id,
                                             @RequestBody UserRequestDTO userRequestDTO){
        boolean update = userService.updateUser(id, userRequestDTO);

        if (update)
            return ResponseEntity.status(200).body("User Updated successfully");
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<UserResponseDTO> fetchSingleUser(@PathVariable Long id){
        return userService.fetchUser(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
