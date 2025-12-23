package com.example.Ecommerce.service;

import com.example.Ecommerce.model.Address;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface AddressService {
    Address createAddress(Long userId, Address address);
    List<Address> getAddressesByUser(Long userId);
    Address getAddressById(Long id);
    Address updateAddress(Long id, Address address);
    void deleteAddress(Long id);

    void deleteAddressById(Address address);
}
