package com.example.Ecommerce.service;


import com.example.Ecommerce.dto.UserRequestDTO;
import com.example.Ecommerce.dto.UserResponseDTO;
import com.example.Ecommerce.model.Users;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

public interface UserService {
    ResponseEntity<UserResponseDTO> createUser(UserRequestDTO dto);

    ResponseEntity<Page<UserResponseDTO>> getAllUsers(Pageable pageable);

    ResponseEntity<UserResponseDTO> getUserById(Long id);

    ResponseEntity<UserResponseDTO> updateUser(Long id, UserRequestDTO dto);

    ResponseEntity<String> deleteUserById(Long id);

    ResponseEntity<String> deleteAllUsers();
}
