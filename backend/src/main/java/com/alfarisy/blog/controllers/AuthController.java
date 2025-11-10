package com.alfarisy.blog.controllers;

import com.alfarisy.blog.domain.dtos.AuthResponse;
import com.alfarisy.blog.domain.dtos.LoginRequest;
import com.alfarisy.blog.services.AuthenticationService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("api/v1/auth")
@AllArgsConstructor
public class AuthController {
    private final AuthenticationService authenticationService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest loginRequest){
        UserDetails userDetails = authenticationService.authentication(
                loginRequest.getEmail(),
                loginRequest.getPassword()
        );

        log.error("error in controller");

        AuthResponse authResponse = AuthResponse
                .builder()
                .token(authenticationService.generateToken(userDetails))
                .expiresIn(86400) // 24 hours in seconds
                .build();

        return ResponseEntity.ok(authResponse);
    }
}
