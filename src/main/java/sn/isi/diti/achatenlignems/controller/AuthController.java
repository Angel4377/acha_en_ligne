package sn.isi.diti.achatenlignems.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import sn.isi.diti.achatenlignems.dto.LoginRequest;
import sn.isi.diti.achatenlignems.dto.RegisterRequest;
import sn.isi.diti.achatenlignems.entities.UserAccount;
import sn.isi.diti.achatenlignems.service.IUserAccountService;
import sn.isi.diti.achatenlignems.service.JwtService;

    @RestController
    @RequestMapping("/auth")
    @RequiredArgsConstructor
    @Tag(name = "Authentification", description = "Register et Login")
    public class AuthController {

        private final IUserAccountService userService;
        private final JwtService jwtService;
        private final PasswordEncoder passwordEncoder;

        @Operation(summary = "Créer un compte")
        @PostMapping("/register")
        public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
            UserAccount user = new UserAccount();
            user.setEmail(request.getEmail());
            user.setPassword(passwordEncoder.encode(request.getPassword()));
            userService.save(user);
            return ResponseEntity.status(HttpStatus.CREATED).body("Compte créé avec succès");
        }

        @Operation(summary = "Se connecter et obtenir un token JWT")
        @PostMapping("/login")
        public ResponseEntity<String> login(@RequestBody LoginRequest request) {
            UserAccount user = userService.findByEmail(request.getEmail())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Identifiants invalides"));

            if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Identifiants invalides");
            }

            return ResponseEntity.ok(jwtService.generateToken(user.getEmail()));
        }

}
