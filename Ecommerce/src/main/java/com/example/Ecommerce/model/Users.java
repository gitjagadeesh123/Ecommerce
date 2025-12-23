package com.example.Ecommerce.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Size(min = 3, max = 50)
    private String name;

    @Email(message = "Invalid email format")
    @NotBlank
    @Column(unique = true)
    private String email;

    @NotBlank
    @Size(min = 6, max = 12, message = "Password must be 6 to 12 characters long")
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{6,12}$",
            message = "Password must contain at least 1 uppercase letter, 1 digit, and 1 special character"
    )
    private String password;

    @NotBlank
    @Pattern(
            regexp = "^[6-9]\\d{9}$",
            message = "Mobile number must be 10 digits and start with 6-9"
    )
    private String phone;

    @NotNull
    private Boolean active;

    // ROLE USING ENUM (USER / ADMIN)
    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RoleType role;

    // ONE USER → MANY ADDRESSES
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Address> addresses;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // SINGLE @PrePersist to handle defaults
    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        if (active == null) {
            active = true;
        }
        if (role == null) {
            role = RoleType.USER;
        }
    }

    // Pre-update for updatedAt
    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
