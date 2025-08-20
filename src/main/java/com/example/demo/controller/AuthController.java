package com.example.demo.controller;

import com.example.demo.dto.*;
import com.example.demo.model.Rol;
import com.example.demo.model.Usuario;
import com.example.demo.repository.RolRepository;
import com.example.demo.repository.UsuarioRepository;
import com.example.demo.security.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.Set;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtService jwtService;
    private final UsuarioRepository userRepo;
    private final RolRepository rolRepo;
    private final PasswordEncoder encoder;

    public AuthController(AuthenticationManager authManager, JwtService jwtService,
                          UsuarioRepository userRepo, RolRepository rolRepo, PasswordEncoder encoder) {
        this.authManager = authManager;
        this.jwtService = jwtService;
        this.userRepo = userRepo;
        this.rolRepo = rolRepo;
        this.encoder = encoder;
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody RegisterRequest req) {
        if (userRepo.findByUsername(req.username()).isPresent())
            return ResponseEntity.badRequest().build();

        Rol roleUser = rolRepo.findByNombre("ROLE_USER").orElseGet(() -> {
            Rol r = new Rol();
            r.setNombre("ROLE_USER");
            return rolRepo.save(r);
        });

        String u = Usuario.builder()
                .username();
//                .password(encoder.encode(req.password()))
//                .roles(Set.of(roleUser))
//                .enabled(true)
//                .build();
//        userRepo.save(u);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest req) {
        authManager.authenticate(new UsernamePasswordAuthenticationToken(req.username(), req.password()));
        String token = jwtService.generateToken(req.username(), Collections.emptyMap());
        return ResponseEntity.ok(new AuthResponse(token));
    }
}
