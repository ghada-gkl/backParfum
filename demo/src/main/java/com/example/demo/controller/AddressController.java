package com.example.demo.controller;

import com.example.demo.domain.Address;
import com.example.demo.service.AddressService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/addresses")
@RequiredArgsConstructor
public class AddressController {
    private final AddressService addressService;

    @GetMapping("/user/{userId}")
    public List<Address> getUserAddresses(@PathVariable Long userId) {
        return addressService.getUserAddresses(userId);
    }

    @GetMapping("/user/{userId}/default")
    public ResponseEntity<Address> getDefaultAddress(@PathVariable Long userId) {
        return addressService.getDefaultAddress(userId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Address> createAddress(@RequestBody CreateAddressRequest request) {
        Address address = addressService.createAddress(
            request.userId,
            request.street,
            request.city,
            request.state,
            request.zipCode,
            request.country,
            request.phoneNumber,
            request.isDefault
        );
        return ResponseEntity.ok(address);
    }

    @PutMapping("/{addressId}")
    public ResponseEntity<Address> updateAddress(
            @PathVariable Long addressId,
            @RequestBody UpdateAddressRequest request) {
        Address address = addressService.updateAddress(
            addressId,
            request.userId,
            request.street,
            request.city,
            request.state,
            request.zipCode,
            request.country,
            request.phoneNumber,
            request.isDefault
        );
        return ResponseEntity.ok(address);
    }

    @DeleteMapping("/{addressId}")
    public ResponseEntity<Void> deleteAddress(
            @PathVariable Long addressId,
            @RequestParam Long userId) {
        addressService.deleteAddress(addressId, userId);
        return ResponseEntity.noContent().build();
    }

    @Data
    public static class CreateAddressRequest {
        private Long userId;
        private String street;
        private String city;
        private String state;
        private String zipCode;
        private String country;
        private String phoneNumber;
        private Boolean isDefault;
    }

    @Data
    public static class UpdateAddressRequest {
        private Long userId;
        private String street;
        private String city;
        private String state;
        private String zipCode;
        private String country;
        private String phoneNumber;
        private Boolean isDefault;
    }
}
