package me.amjath.TodoExample.controller;

import lombok.RequiredArgsConstructor;
import me.amjath.TodoExample.models.User;
import me.amjath.TodoExample.repository.UserRepository;
import me.amjath.TodoExample.service.UserService;
import me.amjath.TodoExample.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
//    @Autowired - Using alt option: RequiredArgsConstructor
    private final UserRepository userRepository;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String password = body.get("password");
        password = passwordEncoder.encode(password);

        // String password = passwordEncoder.encode(body.get("password"));

        if (email.isEmpty() || password.isEmpty()) {
            return new ResponseEntity<>("Email or password empty", HttpStatus.BAD_REQUEST);
        }

        if(userRepository.findByEmail(email).isPresent()) {
            return new ResponseEntity<>("Email already exists", HttpStatus.CONFLICT);
        }
        userService.createUser(User.builder().email(email).password(password).build());
        return new ResponseEntity<>("User registered successfully", HttpStatus.CREATED);
    };

    @PostMapping("/login")
    // Note the ? on the return type
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String password = body.get("password");

        if (email.isEmpty() || password.isEmpty()) {
            return new ResponseEntity<>("Email or password empty", HttpStatus.BAD_REQUEST);
        }

        var optionalUser = userRepository.findByEmail(email);

        if(optionalUser.isEmpty()) {
            return new ResponseEntity<>("User not registered", HttpStatus.UNAUTHORIZED);
        }

        User user = optionalUser.get();
        if (!passwordEncoder.matches(password, user.getPassword())) {
            return new ResponseEntity<>("Invalid Email or Password", HttpStatus.UNAUTHORIZED);
        }
        String token = jwtUtil.generateToken(email);
        return ResponseEntity.ok(Map.of("token", token));
    }
}
