package ir.jjiitv.jamjam.controllers.admin;

import ir.jjiitv.jamjam.dto.AdminCreateDto;
import ir.jjiitv.jamjam.dto.AdminResponseDTO;
import ir.jjiitv.jamjam.dto.AdminUpdateDto;
import ir.jjiitv.jamjam.entities.Admin;
import ir.jjiitv.jamjam.services.AdminService;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.server.ResponseStatusException;


@RestController
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private AdminService adminService;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/me")
    public ResponseEntity<AdminResponseDTO> getMe(Authentication authentication) {
        Admin admin = (Admin) authentication.getPrincipal();
        return adminService.getAdminById(admin.getId()).map(a -> {
            AdminResponseDTO dto = new AdminResponseDTO();
            BeanUtils.copyProperties(a, dto);
            return dto;
        }).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    //todo search
    @GetMapping
    public ResponseEntity<Page<AdminResponseDTO>> getAdminsPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Admin> adminPage = adminService.getAdmins(pageable);

        Page<AdminResponseDTO> dtoPage = adminPage.map(admin -> {
            AdminResponseDTO dto = new AdminResponseDTO();
            dto.setId(admin.getId());
            dto.setEmail(admin.getEmail());
            dto.setFirstName(admin.getFirstName());
            dto.setLastName(admin.getLastName());
            return dto;
        });

        return ResponseEntity.ok(dtoPage);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdminResponseDTO> getAdminById(@PathVariable Long id) {
        return adminService.getAdminById(id).map(admin -> {
            AdminResponseDTO dto = new AdminResponseDTO();
            BeanUtils.copyProperties(admin, dto);
            return dto;
        }).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<AdminResponseDTO> createAdmin(@RequestBody @Valid AdminCreateDto adminCreateDto) {

        Admin admin = new Admin();
        admin.setEmail(adminCreateDto.getEmail());
        admin.setPassword(passwordEncoder.encode(adminCreateDto.getPassword()));
        admin.setFirstName(adminCreateDto.getFirstName());
        admin.setLastName(adminCreateDto.getLastName());

        if (adminService.getByEmail(admin.getEmail()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }

        Admin savedAdmin = adminService.createAdmin(admin);
        AdminResponseDTO responseDTO = new AdminResponseDTO();
        BeanUtils.copyProperties(savedAdmin, responseDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);

    }

    @PutMapping("/{id}")
    public ResponseEntity<AdminResponseDTO> updateAdmin(@PathVariable Long id, @RequestBody @Valid AdminUpdateDto adminDetails) {
        try {
            // Create an Admin entity instance to copy properties into.
            Admin adminToUpdate = new Admin();
            BeanUtils.copyProperties(adminDetails, adminToUpdate);

            // Hash the password if a new one is provided.
            if (adminDetails.getPassword() != null && !adminDetails.getPassword().isEmpty()) {
                adminToUpdate.setPassword(passwordEncoder.encode(adminDetails.getPassword()));
            } else {
                // Retrieve the existing password so it remains unchanged.
                Admin existingAdmin = adminService.getAdminById(id)
                        .orElseThrow(() -> new RuntimeException("Admin not found with id " + id));
                adminToUpdate.setPassword(existingAdmin.getPassword());
            }

            // Update the admin using the service. Ensure your service expects an Admin entity.
            Admin updatedAdmin = adminService.updateAdmin(id, adminToUpdate);

            // Create the response DTO and copy properties from the updated admin.
            AdminResponseDTO responseDTO = new AdminResponseDTO();
            BeanUtils.copyProperties(updatedAdmin, responseDTO);

            return ResponseEntity.ok(responseDTO);
        } catch (RuntimeException e) {
            // Log the exception or handle it appropriately.
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAdmin(@PathVariable Long id) {
        adminService.deleteAdmin(id);
        return ResponseEntity.noContent().build();
    }
}
