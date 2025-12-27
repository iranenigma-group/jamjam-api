package ir.jjiitv.jamjam.controllers;

import ir.jjiitv.jamjam.dto.AuthResponseDTO;
import ir.jjiitv.jamjam.dto.LoginDTO;
import ir.jjiitv.jamjam.dto.SignupDTO;
import ir.jjiitv.jamjam.dto.UserResponseDTO;
import ir.jjiitv.jamjam.entities.User;
import ir.jjiitv.jamjam.security.JwtTokenUtil;
import ir.jjiitv.jamjam.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.Collections;
import java.util.Map;

@RestController
public class AuthController {

    @Autowired
    private final UserService userService;
    @Autowired
    private final JwtTokenUtil jwtTokenUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public AuthController(UserService userService, JwtTokenUtil jwtTokenUtil) {
        this.userService = userService;
        this.jwtTokenUtil = jwtTokenUtil;
    }

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@Valid @RequestBody SignupDTO signupDTO) {
        // Create new user entity from DTO
        User user = new User();
        user.setUsername(signupDTO.getUsername());
        user.setPassword(signupDTO.getPassword());
        user.setEmail(signupDTO.getEmail());
//        user.setFirstName(signupDTO.getFirstName());
//        user.setLastName(signupDTO.getLastName());

        try {
            // Save the user (password encoding is handled inside createUser)
            User createdUser = userService.createUser(user);
            // Generate token based on username
            String token = jwtTokenUtil.generateJwtToken(createdUser.getUsername());

            AuthResponseDTO response = new AuthResponseDTO();
            response.setToken(token);
            response.setMessage("کاربر با موفقیت ثبت نام شد");
            return ResponseEntity.status(201).body(response);
        } catch (DataIntegrityViolationException ex) {
            Throwable root = ex.getRootCause();
            System.out.println("DB error: {}" +( root == null ? ex.getMessage() : root.getMessage()));

            String errorMsg = "خطا: نام کاربری یا ایمیل قبلاً ثبت شده است.";
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", errorMsg));
        }
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginDTO loginDTO) {
        try {
            User user = userService.loadUserByUsername(loginDTO.getUsername());

            // If user is null (as a safeguard), return an error message.
            if (user == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(Collections.singletonMap("error", "User not found"));
            }

            if (user == null || !passwordEncoder.matches(loginDTO.getPassword(), user.getPassword())) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(Collections.singletonMap("error", "نام کاربری یا رمز عبور اشتباه است"));
            }
            String token = jwtTokenUtil.generateJwtToken(loginDTO.getUsername());
            AuthResponseDTO response = new AuthResponseDTO();
            response.setToken(token);
            response.setMessage("با موفقیت وارد شدید");
            return ResponseEntity.ok(response);
        } catch (AuthenticationException ex) {
            String errorMsg = "نام کاربری یا رمز عبور اشتباه است";
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", errorMsg));
        }
    }

    @GetMapping("/auth/me")
    public ResponseEntity<UserResponseDTO> me(Authentication authentication) {
        User user = (User) authentication.getPrincipal();

        return ResponseEntity.ok(UserResponseDTO.fromEntity(user));
    }
}
