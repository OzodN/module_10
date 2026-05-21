package dev.ozodn.module_10.post.controller;

import dev.ozodn.module_10.post.dto.CreateUserRequest;
import dev.ozodn.module_10.post.dto.UserResponse;
import dev.ozodn.module_10.post.entity.User;
import dev.ozodn.module_10.post.service.CacheService;
import dev.ozodn.module_10.post.service.MailService;
import dev.ozodn.module_10.post.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final MailService mailService;
    private final CacheService cacheService;

/*    @GetMapping
    @Operation(summary = "Get all posts")
    public ResponseEntity<List<UserResponse>> getAll() {
        return ResponseEntity.ok(userService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get post by ID")
    public ResponseEntity<UserResponse> get(@PathVariable String id) {
        return ResponseEntity.ok(userService.get(id));
    }*/

    @PostMapping
    @Operation(summary = "Create user")
    public ResponseEntity<User> create(@RequestBody CreateUserRequest request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userService.create(request));
    }

    @PostMapping("/smtp/on-off")
    @Operation(summary = "Turn on/off SMTP server")
    public ResponseEntity<Boolean> turnOnOffSMTPServer() {
        return ResponseEntity.ok(mailService.turnOnOffSMTPServer());
    }

    @GetMapping("/cache")
    @Operation(summary = "Cache data if SMTP server is off")
    public ResponseEntity<ConcurrentHashMap<Object, Map<String, Object>>> getCache() {
        return ResponseEntity.ok(cacheService.getCache());
    }

/*    @PutMapping
    @Operation(summary = "Update post")
    public ResponseEntity<Void> update(@Valid @RequestBody UpdatePostRequest request) {
        userService.update(request);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete post")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }*/
}
