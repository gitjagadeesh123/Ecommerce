package com.example.Ecommerce.Respository;


import com.example.Ecommerce.model.Users;
import jakarta.validation.constraints.Email;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;


public interface UserRepository extends JpaRepository<Users,Long> {

    boolean existsByEmail(@Email String email);
}
