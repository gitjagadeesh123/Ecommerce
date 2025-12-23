package com.example.Ecommerce.service;

import com.example.Ecommerce.Exception.EmailAlreadyExistsException;
import com.example.Ecommerce.Respository.UserRepository;
import com.example.Ecommerce.dto.UserRequestDTO;
import com.example.Ecommerce.dto.UserResponseDTO;
import com.example.Ecommerce.model.Users;
import com.example.Ecommerce.Exception.ResourceNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    // ---------------- Create User ----------------
    @Override
    public ResponseEntity<UserResponseDTO> createUser(UserRequestDTO dto) {
        // Check if email already exists
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new EmailAlreadyExistsException("Email already exists: " + dto.getEmail());
        }

        Users user = new Users();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword()); // Later encrypt
        user.setPhone(dto.getPhone());
        user.setRole(dto.getRole());
        user.setActive(true);

        Users savedUser = userRepository.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapToDTO(savedUser));
    }

    // ---------------- Get All Users ----------------
    @Override
    public ResponseEntity<Page<UserResponseDTO>> getAllUsers(Pageable pageable) {
        Page<UserResponseDTO> usersPage = userRepository.findAll(pageable)
                .map(this::mapToDTO);
        return ResponseEntity.ok(usersPage);
    }

    // ---------------- Get User By ID ----------------
    @Override
    public ResponseEntity<UserResponseDTO> getUserById(Long id) {
        Users users = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        // Return DTO
        return ResponseEntity.ok(mapToDTO(users));
    }

    // ---------------- Update User ----------------
    @Override
    public ResponseEntity<UserResponseDTO> updateUser(Long id, UserRequestDTO dto) {
        Users user = getUserEntity(id); // Throw ResourceNotFoundException if not found

        user.setName(dto.getName());
        user.setPhone(dto.getPhone());
        user.setRole(dto.getRole());

        Users updatedUser = userRepository.save(user);
        return ResponseEntity.ok(mapToDTO(updatedUser));
    }

    // ---------------- Delete User By ID ----------------
    @Override
    public ResponseEntity<String> deleteUserById(Long id) {
        Users users = getUserEntity(id);
        users.setActive(false);
        userRepository.save(users);
        return ResponseEntity.ok("User deactivated successfully with ID: " + id);
    }

    // ---------------- Delete All Users ----------------
    @Override
    public ResponseEntity<String> deleteAllUsers() {
        userRepository.deleteAll();
        return ResponseEntity.ok("All users deleted successfully");
    }

    // ---------------- Private Helper Methods ----------------

    /**
     * Fetches a user by ID.
     * Throws ResourceNotFoundException if user does not exist.
     */
    private Users getUserEntity(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    /**
     * Maps Users entity to UserResponseDTO.
     */
    private UserResponseDTO mapToDTO(Users user) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhone());
        dto.setActive(user.getActive());
        dto.setRole(user.getRole());
        return dto;
    }
}
