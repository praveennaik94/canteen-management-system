package com.canteen.app.service;

import com.canteen.app.config.JwtService;
import com.canteen.app.dto.LoginRequest;
import com.canteen.app.dto.LoginResponse;
import com.canteen.app.dto.RegisterRequest;
import com.canteen.app.model.College;
import com.canteen.app.model.Role;
import com.canteen.app.model.User;
import com.canteen.app.repository.CollegeRepository;
import com.canteen.app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final CollegeRepository collegeRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    // ✅ Register
    public String register(RegisterRequest request) {

        // Check duplicate email
        if (userRepository.existsByEmail(request.getEmail())) {
            return "Email already registered!";
        }

        // Parse role
        Role role;
        try {
            role = Role.valueOf(request.getRole().toUpperCase());
        } catch (IllegalArgumentException e) {
            return "Invalid role! Use STUDENT, COLLEGE_ADMIN or SUPER_ADMIN";
        }

        // Build user
        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(role)
                .mobile(request.getMobile())
                .build();

        // Assign college for STUDENT and COLLEGE_ADMIN
        if (role == Role.STUDENT || role == Role.COLLEGE_ADMIN) {
            if (request.getCollegeId() == null) {
                return "College ID is required for STUDENT and COLLEGE_ADMIN";
            }
            College college = collegeRepository.findById(request.getCollegeId())
                    .orElseThrow(() -> new RuntimeException("College not found"));
            user.setCollege(college);
        }

        userRepository.save(user);
        return "User registered successfully!";
    }

    // ✅ Login
    public LoginResponse login(LoginRequest request) {

        // Authenticate — throws exception if wrong credentials
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        // Load user
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Build UserDetails for token generation
        org.springframework.security.core.userdetails.UserDetails userDetails =
                org.springframework.security.core.userdetails.User.builder()
                        .username(user.getEmail())
                        .password(user.getPassword())
                        .roles(user.getRole().name())
                        .build();

        // Generate JWT token
        String token = jwtService.generateToken(userDetails);

        return LoginResponse.builder()
                .token(token)
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole().name())
                .collegeId(user.getCollege() != null ? user.getCollege().getId() : null)
                .build();
    }
}