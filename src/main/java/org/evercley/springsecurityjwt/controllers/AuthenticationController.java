package org.evercley.springsecurityjwt.controllers;

import io.swagger.v3.oas.annotations.Operation;
import org.evercley.springsecurityjwt.entities.Users;
import org.evercley.springsecurityjwt.services.AuthenticationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("authentication")
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    public AuthenticationController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping("authenticate")
    @Operation(summary = "Retorna o token de autenticação")
    public ResponseEntity<Map<String, String>> authenticate(@RequestBody Users users) {
        String token = authenticationService.authenticate(
                new UsernamePasswordAuthenticationToken(users.getUsername(), users.getPassword()));
        return ResponseEntity.ok(Map.of("token", token));
    }
}
