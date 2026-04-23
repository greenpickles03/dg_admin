package com.dg.admin.controller;


import com.dg.admin.dto.CreateRequestDTO;
import com.dg.admin.dto.LoginRequestDTO;
import com.dg.admin.dto.ResponseDTO;
import com.dg.admin.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<ResponseDTO> register(@RequestBody CreateRequestDTO request) {
        // Implement registration logic here
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userService.createAccount(request));
    }

    @PostMapping("/login")
    public ResponseEntity<ResponseDTO> login(@RequestBody LoginRequestDTO request) {
        return ResponseEntity.ok(userService.loginAccount(request));
    }

    @GetMapping("/validate")
    public ResponseEntity<ResponseDTO> validate(@RequestHeader("Authorization") String authHeader) {
        return ResponseEntity.ok(userService.validateToken(authHeader));
    }
}

