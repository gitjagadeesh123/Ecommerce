package com.example.Ecommerce.Respository;

import com.example.Ecommerce.model.Address;
import com.example.Ecommerce.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AddressRepository extends JpaRepository<Address, Long> {


    boolean existsByUserAndStreetAndCityAndStateAndCountryAndZipCode(
            Users user,
            String street,
            String city,
            String state,
            String country,
            String zipCode
    );

    List<Address> findByUser(Users user);
}
