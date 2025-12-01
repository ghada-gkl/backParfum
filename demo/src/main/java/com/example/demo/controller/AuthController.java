package com.example.demo.controller;

import com.example.demo.domain.AppUser;
import com.example.demo.service.UserService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
<<<<<<< HEAD
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Slf4j
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;
    private final AuthenticationManager authenticationManager;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req, HttpServletRequest request) {
        try {
            log.info("Login attempt for username: {}", req.username);
            
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.username, req.password)
            );
            
            log.info("Authentication successful for: {}", req.username);
            SecurityContextHolder.getContext().setAuthentication(authentication);
            
            // Create session
            HttpSession session = request.getSession(true);
            session.setAttribute("SPRING_SECURITY_CONTEXT", SecurityContextHolder.getContext());
            log.info("Session created with ID: {}", session.getId());
            
            AppUser user = userService.findByUsername(req.username)
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            log.info("User found with role: {}", user.getRole());
            
            // Return user with role
            UserResponse response = new UserResponse();
            response.id = user.getId();
            response.username = user.getUsername();
            response.email = user.getEmail();
            response.fullName = user.getFullName();
            response.phoneNumber = user.getPhoneNumber();
            response.role = user.getRole().name();
            
            return ResponseEntity.ok(response);
        } catch (org.springframework.security.authentication.BadCredentialsException e) {
            log.error("Bad credentials for username: {}", req.username);
            return ResponseEntity.status(401).body("Nom d'utilisateur ou mot de passe incorrect. Veuillez réessayer.");
        } catch (org.springframework.security.core.userdetails.UsernameNotFoundException e) {
            log.error("Username not found: {}", req.username);
            return ResponseEntity.status(401).body("Ce nom d'utilisateur n'existe pas. Veuillez vérifier ou créer un compte.");
        } catch (Exception e) {
            log.error("Login error for username: {}", req.username, e);
            return ResponseEntity.status(401).body("Erreur de connexion. Veuillez vérifier vos identifiants.");
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req){
        try {
            // Check if username already exists
            if (userService.findByUsername(req.username).isPresent()) {
                return ResponseEntity.status(400).body("Ce nom d'utilisateur est déjà utilisé. Veuillez en choisir un autre.");
            }
            
            // Check if email already exists
            if (userService.findByEmail(req.email).isPresent()) {
                return ResponseEntity.status(400).body("Cet email est déjà utilisé. Veuillez en utiliser un autre.");
            }
            
            AppUser user = userService.register(req.username, req.email, req.password);
            
            // Return user with role
            UserResponse response = new UserResponse();
            response.id = user.getId();
            response.username = user.getUsername();
            response.email = user.getEmail();
            response.fullName = user.getFullName();
            response.phoneNumber = user.getPhoneNumber();
            response.role = user.getRole().name();
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(400).body("Erreur lors de l'inscription. Veuillez vérifier vos informations.");
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        SecurityContextHolder.clearContext();
        return ResponseEntity.ok("Logged out successfully");
    }

    @GetMapping("/me")
    public ResponseEntity<?> me(Authentication auth){
        if (auth == null || !auth.isAuthenticated()) {
            return ResponseEntity.status(401).body("Not authenticated");
        }
        AppUser user = userService.findByUsername(auth.getName())
            .orElseThrow(() -> new RuntimeException("User not found"));
            
        UserResponse response = new UserResponse();
        response.id = user.getId();
        response.username = user.getUsername();
        response.email = user.getEmail();
        response.fullName = user.getFullName();
        response.phoneNumber = user.getPhoneNumber();
        response.role = user.getRole().name();
        
        return ResponseEntity.ok(response);
    }

    @Data
    public static class LoginRequest {public String username; public String password;}
    
    @Data
    public static class RegisterRequest {public String username; public String email; public String password;}
    
    @Data
    public static class UserResponse {
        public Long id;
        public String username;
        public String email;
        public String fullName;
        public String phoneNumber;
        public String role;
    }
}

=======
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<AppUser> register(@RequestBody RegisterRequest req){
        return ResponseEntity.ok(userService.register(req.username, req.email, req.password));
    }

    @GetMapping("/me")
    public ResponseEntity<String> me(Authentication auth){
        return ResponseEntity.ok(auth.getName());
    }

    @Data
    public static class RegisterRequest {public String username; public String email; public String password;}
}
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
