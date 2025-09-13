package org.evercley.springsecurityjwt.controllers;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("private")
public class PrivateController {

    @GetMapping
    @Operation(security = @SecurityRequirement(name = "X-Auth-Token"))
    public ResponseEntity<String> privateController(Authentication authentication) {
        String name = authentication.getName();
        return ResponseEntity.ok("Private Controller autenticado " + name);
    }
}
