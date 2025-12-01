package com.example.demo.service;

import com.example.demo.domain.Address;
import com.example.demo.domain.AppUser;
import com.example.demo.repository.AddressRepository;
import com.example.demo.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AddressService {
    private final AddressRepository addressRepository;
    private final AppUserRepository userRepository;

    public List<Address> getUserAddresses(Long userId) {
        return addressRepository.findByUserId(userId);
    }

    public Optional<Address> getDefaultAddress(Long userId) {
        return addressRepository.findByUserIdAndIsDefaultTrue(userId);
    }

    @Transactional
    public Address createAddress(Long userId, String street, String city, String state, 
                                  String zipCode, String country, String phoneNumber, Boolean isDefault) {
        AppUser user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // If this is set as default, unset all other defaults
        if (Boolean.TRUE.equals(isDefault)) {
            List<Address> userAddresses = addressRepository.findByUserId(userId);
            userAddresses.forEach(addr -> addr.setIsDefault(false));
            addressRepository.saveAll(userAddresses);
        }

        Address address = Address.builder()
                .user(user)
                .street(street)
                .city(city)
                .state(state)
                .zipCode(zipCode)
                .country(country)
                .phoneNumber(phoneNumber)
                .isDefault(isDefault != null ? isDefault : false)
                .build();

        return addressRepository.save(address);
    }

    @Transactional
    public Address updateAddress(Long addressId, Long userId, String street, String city, 
                                  String state, String zipCode, String country, 
                                  String phoneNumber, Boolean isDefault) {
        Address address = addressRepository.findById(addressId)
                .orElseThrow(() -> new RuntimeException("Address not found"));

        if (!address.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized to update this address");
        }

        if (Boolean.TRUE.equals(isDefault)) {
            List<Address> userAddresses = addressRepository.findByUserId(userId);
            userAddresses.forEach(addr -> addr.setIsDefault(false));
            addressRepository.saveAll(userAddresses);
        }

        address.setStreet(street);
        address.setCity(city);
        address.setState(state);
        address.setZipCode(zipCode);
        address.setCountry(country);
        address.setPhoneNumber(phoneNumber);
        address.setIsDefault(isDefault != null ? isDefault : address.getIsDefault());

        return addressRepository.save(address);
    }

    @Transactional
    public void deleteAddress(Long addressId, Long userId) {
        Address address = addressRepository.findById(addressId)
                .orElseThrow(() -> new RuntimeException("Address not found"));

        if (!address.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized to delete this address");
        }

        addressRepository.delete(address);
    }

    public Optional<Address> getAddressById(Long id) {
        return addressRepository.findById(id);
    }
}
