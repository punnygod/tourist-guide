package com.mahaguide.controller;

import com.mahaguide.model.User;
import com.mahaguide.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true") // 👈 Adjust frontend URL
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    static class LoginRequest {
        @NotBlank public String email;
        @NotBlank public String password;
    }

    static class SignupRequest {
        @NotBlank public String name;
        @NotBlank public String email;
        @NotBlank public String password;
    }

    static class ApiResp {
        public boolean ok;
        public String message;

        public ApiResp(boolean ok, String message) {
            this.ok = ok;
            this.message = message;
        }
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResp> login(@Valid @RequestBody LoginRequest req, HttpServletRequest httpRequest) {
        boolean ok = authService.verifyCredentials(req.email, req.password);
        if (!ok) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ApiResp(false, "Invalid email/password"));
        }

        HttpSession session = httpRequest.getSession(true);
        authService.findByEmail(req.email).ifPresent(u -> {
            session.setAttribute("USER_ID", u.getId());
            session.setAttribute("EMAIL", u.getEmail());
        });

        return ResponseEntity.ok(new ApiResp(true, "Logged in"));
    }

    @PostMapping("/signup")
    public ResponseEntity<ApiResp> signup(@Valid @RequestBody SignupRequest req) {
        try {
            authService.registerUser(req.name, req.email, req.password);
            return ResponseEntity.ok(new ApiResp(true, "Account created successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResp(false, e.getMessage()));
        }
    }
}
