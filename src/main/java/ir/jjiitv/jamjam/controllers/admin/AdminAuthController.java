package ir.jjiitv.jamjam.controllers.admin;


import ir.jjiitv.jamjam.dto.AdminLoginRequestDTO;
import ir.jjiitv.jamjam.dto.AdminLoginResponse;
import ir.jjiitv.jamjam.entities.Admin;
import ir.jjiitv.jamjam.security.JwtTokenUtil;
import ir.jjiitv.jamjam.services.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminAuthController {
    @Autowired
    private AdminService adminService;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AdminLoginRequestDTO loginRequest) {
        try {
            // Retrieve the admin by email.
            Admin admin = adminService.findByEmail(loginRequest.getEmail());

            // Verify the password using your configured PasswordEncoder.
            if (!passwordEncoder.matches(loginRequest.getPassword(), admin.getPassword())) {
                return ResponseEntity.status(401).body("Invalid email or password");
            }

            // Generate an admin token (this method should include an admin claim).
            String token = jwtTokenUtil.generateAdminJwtToken(admin.getEmail());

            // Return the token in the response.
            return ResponseEntity.ok(new AdminLoginResponse(token));
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Internal server error: " + e.getMessage());
        }
    }

}