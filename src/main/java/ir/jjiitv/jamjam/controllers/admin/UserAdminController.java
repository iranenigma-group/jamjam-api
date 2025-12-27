package ir.jjiitv.jamjam.controllers.admin;

import ir.jjiitv.jamjam.dto.UserCreateDto;
import ir.jjiitv.jamjam.dto.UserUpdateDto;
import ir.jjiitv.jamjam.entities.User;
import ir.jjiitv.jamjam.services.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/admin/users")
public class UserAdminController {
    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;  // Inject your PasswordEncoder bean

    // GET: Retrieve a paginated list of Users sorted by descending createdAt with optional search (by username, email, firstName, or lastName)
    @GetMapping
    public ResponseEntity<Page<User>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<User> users = userService.getAllUsers(pageable, search);
        return ResponseEntity.ok(users);
    }

    // GET: Retrieve a single User by id
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return userService.getUserById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Create a new User using UserCreateDto (request DTO only)
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody @Valid UserCreateDto createDto) {
        User user = new User();
        BeanUtils.copyProperties(createDto, user);
        user.setPassword(passwordEncoder.encode(createDto.getPassword()));
        User createdUser = userService.createUserAdmin(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
    }

    // PUT: Update an existing User using UserUpdateDto (request DTO only)
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody @Valid UserUpdateDto updateDto) {
        User existingUser = userService.getUserById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found with id " + id));
        // Copy properties from DTO to entity
        BeanUtils.copyProperties(updateDto, existingUser);
        // Update password only if provided and hash it
        if (updateDto.getPassword() != null && !updateDto.getPassword().isEmpty()) {
            existingUser.setPassword(passwordEncoder.encode(updateDto.getPassword()));
        }
        User updatedUser = userService.updateUser(id, existingUser);
        return ResponseEntity.ok(updatedUser);
    }

    // DELETE: Delete a User by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

}
