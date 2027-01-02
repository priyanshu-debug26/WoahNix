package com.woahnix_backend.controller;

import com.woahnix_backend.dto.LoginRequestDTO;
import com.woahnix_backend.dto.RegisterRequestDTO;
import com.woahnix_backend.dto.UserResponseDTO;
import com.woahnix_backend.model.User;
import com.woahnix_backend.service.JwtService;
import com.woahnix_backend.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final JwtService jwtService;

    public AuthController(UserService userService, JwtService jwtService){
        this.userService = userService;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public UserResponseDTO register(@Valid @RequestBody RegisterRequestDTO request){

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        User savedUser = userService.registerUser(user);

        UserResponseDTO response = new UserResponseDTO();
        response.setId(savedUser.getId());
        response.setEmail(savedUser.getEmail());
        response.setUsername(savedUser.getUsername());

        return response;
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponseDTO> login(@Valid @RequestBody LoginRequestDTO request){

        User user = userService.login(request);

        String token = jwtService.generateToken(user.getId());

        ResponseCookie myCookie = ResponseCookie.from("token", token)
                .httpOnly(true)
                .secure(false)
                .path("/")
                .sameSite("Lax")
                .maxAge(604800)
                .build();

        UserResponseDTO response = new UserResponseDTO();
        response.setEmail(user.getEmail());
        response.setId(user.getId());
        response.setUsername(user.getUsername());

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, myCookie.toString())
                .body(response);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(){
        ResponseCookie expired = ResponseCookie.from("token", "")
                .httpOnly(true)
                .path("/")
                .maxAge(0)
                .secure(false)
                .sameSite("Lax")
                .build();

        return ResponseEntity.noContent()
                .header(HttpHeaders.SET_COOKIE, expired.toString())
                .build();
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponseDTO> getMe(Authentication authentication){
        String accountId = authentication.getName();

        User user = userService.getUserById(accountId);

        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        return ResponseEntity.ok(dto);
    }
}
