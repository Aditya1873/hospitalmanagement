package com.hms.hms_backend.service.impl;

import com.hms.hms_backend.dto.LoginRequest;
import com.hms.hms_backend.dto.RegisterRequest;
import com.hms.hms_backend.dto.AdminRegisterRequest;
import com.hms.hms_backend.model.Patient;
import com.hms.hms_backend.model.User;
import com.hms.hms_backend.repository.PatientRepository;
import com.hms.hms_backend.repository.UserRepository;
import com.hms.hms_backend.service.AuthService;
import com.hms.hms_backend.config.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PatientRepository patientRepository;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    /**
     * Register Patient (User + Patient table)
     */
    @Override
    public ResponseEntity<Map<String, Object>> registerPatient(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        // Save User
        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(User.Role.ROLE_PATIENT)
                .active(true)
                .build();

        User savedUser = userRepository.save(user);

        // Create Patient Profile
        Patient patient = Patient.builder()
                .user(savedUser)
                .age(0)
                .gender("Not Provided")
                .bloodGroup("Not Provided")
                .address("Not Provided")
                .phone("Not Provided")
                .build();

        patientRepository.save(patient);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Patient registered successfully!");
        response.put("userId", savedUser.getId());

        return ResponseEntity.ok(response);
    }

    /**
     * Register Admin
     */
    @Override
    public ResponseEntity<Map<String, Object>> registerAdmin(AdminRegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        User admin = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(User.Role.ROLE_ADMIN)
                .active(true)
                .build();

        userRepository.save(admin);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Admin registered successfully!");

        return ResponseEntity.ok(response);
    }

    /**
     * Login (Patient / Doctor / Admin)
     */
    @Override
    public ResponseEntity<Map<String, Object>> login(LoginRequest request) {

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmail(),
                            request.getPassword()
                    )
            );
        } catch (BadCredentialsException e) {
            throw new BadCredentialsException("Invalid email or password");
        }

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtTokenProvider.generateTokenFromUser(user);

        Map<String, Object> response = new HashMap<>();
        response.put("token", token);
        response.put("role", user.getRole().name());
        response.put("fullName", user.getFullName());
        response.put("email", user.getEmail());
        response.put("id", user.getId());

        return ResponseEntity.ok(response);
    }
}
