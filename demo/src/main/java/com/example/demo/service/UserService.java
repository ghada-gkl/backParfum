package com.example.demo.service;

import com.example.demo.domain.AppUser;
import com.example.demo.domain.UserRole;
import com.example.demo.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

<<<<<<< HEAD
import java.util.List;
=======
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {
    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AppUser register(String username, String email, String rawPassword){
        AppUser user = AppUser.builder()
                .username(username)
                .email(email)
                .passwordHash(passwordEncoder.encode(rawPassword))
                .role(UserRole.CUSTOMER)
                .build();
        return userRepository.save(user);
    }

    public Optional<AppUser> findByUsername(String username){return userRepository.findByUsername(username);}
<<<<<<< HEAD
    
    public Optional<AppUser> findByEmail(String email){return userRepository.findByEmail(email);}
    
    public Optional<AppUser> byId(Long id){return userRepository.findById(id);}
    
    public List<AppUser> getAllUsers(){return userRepository.findAll();}
    
    public AppUser getUserById(Long id){
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }
    
    public AppUser updateUser(Long id, String fullName, String email, String phoneNumber){
        AppUser user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        if(fullName != null) user.setFullName(fullName);
        if(email != null) user.setEmail(email);
        if(phoneNumber != null) user.setPhoneNumber(phoneNumber);
        return userRepository.save(user);
    }
    
    public void deleteUser(Long id){
        userRepository.deleteById(id);
    }
    
    public AppUser save(AppUser user) {
        return userRepository.save(user);
    }
}

=======
}
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
