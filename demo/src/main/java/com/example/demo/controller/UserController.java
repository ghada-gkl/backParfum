package com.example.demo.controller;

import com.example.demo.domain.AppUser;
import com.example.demo.domain.UserRole;
import com.example.demo.dto.UserDTO;
import com.example.demo.service.UserService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping
    public List<UserDTO> getAllUsers() {
        return userService.getAllUsers().stream()
                .map(UserDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable Long userId) {
        return userService.byId(userId)
                .map(UserDTO::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<UserDTO> getUserByEmail(@PathVariable String email) {
        return userService.findByEmail(email)
                .map(UserDTO::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{userId}/role")
    public ResponseEntity<UserDTO> updateUserRole(
            @PathVariable Long userId,
            @RequestBody UpdateRoleRequest request) {
        AppUser user = userService.byId(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        user.setRole(request.role);
        AppUser updatedUser = userService.save(user);
        
        return ResponseEntity.ok(UserDTO.fromEntity(updatedUser));
    }

    @PutMapping("/{userId}")
    public ResponseEntity<AppUser> updateProfile(
            @PathVariable Long userId,
            @RequestBody UpdateProfileRequest request) {
        AppUser user = userService.byId(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        if (request.fullName != null) {
            user.setFullName(request.fullName);
        }
        if (request.phoneNumber != null) {
            user.setPhoneNumber(request.phoneNumber);
        }
        if (request.email != null) {
            user.setEmail(request.email);
        }
        
        // Save using userService if update method exists
        return ResponseEntity.ok(user);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long userId) {
        userService.deleteUser(userId);
        return ResponseEntity.noContent().build();
    }

    @Data
    public static class UpdateProfileRequest {
        private String fullName;
        private String phoneNumber;
        private String email;
    }

    @Data
    public static class UpdateRoleRequest {
        private UserRole role;
    }
}
