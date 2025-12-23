package com.example.Ecommerce.controller;

import com.example.Ecommerce.dto.UserRequestDTO;
import com.example.Ecommerce.dto.UserResponseDTO;
import com.example.Ecommerce.model.Users;
import com.example.Ecommerce.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

        @PostMapping("/adduser")
        public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody UserRequestDTO dto) {
            return userService.createUser(dto);
        }

    @GetMapping
    public ResponseEntity<Page<UserResponseDTO>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir
    ) {
        // Create Pageable object with sort direction
        Pageable pageable = PageRequest.of(
                page,
                size,
                sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending()
        );

        return userService.getAllUsers(pageable);
    }


    @GetMapping("/{id}")
        public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long id) {
            return userService.getUserById(id);
        }

        @PutMapping("/{id}")
        public ResponseEntity<UserResponseDTO> updateUser(@PathVariable Long id, @RequestBody UserRequestDTO dto) {
            return userService.updateUser(id, dto);
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<String> deleteUserById(@PathVariable Long id) {
            return userService.deleteUserById(id);
        }

        @DeleteMapping("/deleteAll")
        public ResponseEntity<String> deleteAllUsers() {
            return userService.deleteAllUsers();
        }


}
