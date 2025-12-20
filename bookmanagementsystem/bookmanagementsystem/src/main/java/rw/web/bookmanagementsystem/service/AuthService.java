package rw.web.bookmanagementsystem.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import rw.web.bookmanagementsystem.dto.AuthRequest;
import rw.web.bookmanagementsystem.dto.AuthResponse;
import rw.web.bookmanagementsystem.dto.SignupRequest;
import rw.web.bookmanagementsystem.dto.CreateUserRequest;
import rw.web.bookmanagementsystem.module.User;
import rw.web.bookmanagementsystem.repository.UserRepository;
import rw.web.bookmanagementsystem.security.JwtUtil;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public AuthResponse signup(SignupRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already in use");
        }

        User user = User.builder()
                .email(request.getEmail())
                .fullName(request.getFullName())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(rw.web.bookmanagementsystem.module.Role.ROLE_USER)
                .build();

        userRepository.save(user);
        String token = jwtUtil.generateToken(user.getEmail(), java.util.List.of(user.getRole().name()));
        return new AuthResponse(token, user.getRole().name());
    }

    public AuthResponse createUser(CreateUserRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already in use");
        }

        rw.web.bookmanagementsystem.module.Role role = parseRole(request.getRole());

        User user = User.builder()
                .email(request.getEmail())
                .fullName(request.getFullName())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(role)
                .build();

        userRepository.save(user);
        String token = jwtUtil.generateToken(user.getEmail(), java.util.List.of(user.getRole().name()));
        return new AuthResponse(token, user.getRole().name());
    }
    private rw.web.bookmanagementsystem.module.Role parseRole(String roleStr) {
        if (roleStr == null || roleStr.isBlank()) return rw.web.bookmanagementsystem.module.Role.ROLE_USER;
        String normalized = roleStr.trim().toUpperCase();
        if (!normalized.startsWith("ROLE_")) normalized = "ROLE_" + normalized;
        try {
            return rw.web.bookmanagementsystem.module.Role.valueOf(normalized);
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Invalid role: " + roleStr + ". Use ADMIN, LIBRARIAN or USER.");
        }
    }
    public AuthResponse login(AuthRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("User not found after authentication"));

        String token = jwtUtil.generateToken(user.getEmail(), java.util.List.of(user.getRole().name()));
        return new AuthResponse(token, user.getRole().name());
    }

    public java.util.List<rw.web.bookmanagementsystem.dto.UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(user -> new rw.web.bookmanagementsystem.dto.UserResponse(user.getId(), user.getEmail(), user.getFullName(), user.getRole()))
                .toList();
    }

    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new IllegalArgumentException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
    }
}