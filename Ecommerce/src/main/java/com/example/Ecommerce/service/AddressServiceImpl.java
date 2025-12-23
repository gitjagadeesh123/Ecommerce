package com.example.Ecommerce.service;

import com.example.Ecommerce.Respository.AddressRepository;
import com.example.Ecommerce.Respository.UserRepository;
import com.example.Ecommerce.model.Address;
import com.example.Ecommerce.model.Users;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@AllArgsConstructor
public class AddressServiceImpl implements AddressService{
    private final AddressRepository addressRepository;
    private final UserRepository userRepository;
    @Override
    public Address createAddress(Long userId, Address address) {

        Users user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));


        boolean exists = addressRepository.existsByUserAndStreetAndCityAndStateAndCountryAndZipCode(
                user,
                address.getStreet(),
                address.getCity(),
                address.getState(),
                address.getCountry(),
                address.getZipCode()
        );

        if (exists) {
            throw new RuntimeException("Duplicate address not allowed for the same user");
        }

        address.setUser(user);

        return addressRepository.save(address);
    }


    @Override
    public List<Address> getAddressesByUser(Long userId) {
        Users user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id " + userId));
        return addressRepository.findByUser(user);
    }

    @Override
    public Address getAddressById(Long id) {
        return addressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Address not found with id " + id));
    }

    @Override
    public Address updateAddress(Long id, Address address) {
        Address existingAddress = addressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Address not found with id " + id));

        existingAddress.setStreet(address.getStreet());
        existingAddress.setCity(address.getCity());
        existingAddress.setState(address.getState());
        existingAddress.setCountry(address.getCountry());
        existingAddress.setZipCode(address.getZipCode());
        //existingAddress.setUser(address.getUser()); // if needed

        return addressRepository.save(existingAddress);
    }


    @Override
    public void deleteAddress(Long id) {
        Address address = getAddressById(id);
        addressRepository.delete(address);
    }

    @Override
    public void deleteAddressById(Address address) {
        if (addressRepository.existsById(address.getId())) {
            addressRepository.delete(address);
        } else {
            throw new RuntimeException("Address not found with id " + address.getId());
        }
    }


}
