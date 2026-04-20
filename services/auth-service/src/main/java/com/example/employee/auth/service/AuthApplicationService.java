package com.example.employee.auth.service;

import com.example.employee.auth.domain.Role;
import com.example.employee.auth.domain.RoleRepository;
import com.example.employee.auth.domain.UserAccount;
import com.example.employee.auth.domain.UserAccountRepository;
import com.example.employee.auth.security.RoleNames;
import com.example.employee.auth.token.TokenService;
import com.example.employee.auth.web.dto.AuthResponse;
import com.example.employee.auth.web.dto.LoginRequest;
import com.example.employee.auth.web.dto.RegisterRequest;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.temporal.ChronoUnit;

@Service
public class AuthApplicationService {

    private static final long TOKEN_TTL_SECONDS = ChronoUnit.HOURS.getDuration().toSeconds();

    private final UserAccountRepository users;
    private final RoleRepository roles;
    private final Argon2PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public AuthApplicationService(
            UserAccountRepository users,
            RoleRepository roles,
            Argon2PasswordEncoder passwordEncoder,
            TokenService tokenService
    ) {
        this.users = users;
        this.roles = roles;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
    }

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (users.existsByEmailIgnoreCase(request.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already registered");
        }
        Role employeeRole = roles.findByName(RoleNames.EMPLOYEE)
                .orElseThrow(() -> new IllegalStateException("Missing role " + RoleNames.EMPLOYEE));

        UserAccount user = new UserAccount();
        user.setEmail(request.email().trim().toLowerCase());
        user.setPasswordHash(passwordEncoder.encode(request.password()));
        user.setFullName(request.fullName().trim());
        user.addRole(employeeRole);
        users.save(user);

        return AuthResponse.bearer(tokenService.createAccessToken(user), TOKEN_TTL_SECONDS);
    }

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {
        UserAccount user = users.findByEmailIgnoreCase(request.email().trim().toLowerCase())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials"));

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials");
        }

        return AuthResponse.bearer(tokenService.createAccessToken(user), TOKEN_TTL_SECONDS);
    }
}
