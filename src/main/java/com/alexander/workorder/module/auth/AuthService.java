package com.alexander.workorder.module.auth;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    private final UserAccountRepository repository;

    public AuthService(UserAccountRepository repository) {
        this.repository = repository;
    }

    public LoginResponse login(LoginRequest request) {
        if (request == null || request.username() == null || request.username().isBlank()
                || request.password() == null || request.password().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Username dan password wajib diisi");
        }

        UserAccount account = repository.findByUsername(request.username().trim())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Username atau password salah"));

        if (!account.getPassword().equals(request.password())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Username atau password salah");
        }

        return new LoginResponse(
                true,
                account.getUsername(),
                account.getFullName(),
                account.getRole(),
                "Login berhasil sebagai " + account.getRole()
        );
    }
}
