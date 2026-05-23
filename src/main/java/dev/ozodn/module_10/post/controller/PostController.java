package dev.ozodn.module_10.post.controller;

import dev.ozodn.module_10.post.dto.CreatePostRequest;
import dev.ozodn.module_10.post.dto.PostResponse;
import dev.ozodn.module_10.post.dto.UpdatePostRequest;
import dev.ozodn.module_10.post.entity.Post;
import dev.ozodn.module_10.post.service.PostService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

/*    @GetMapping
    @Operation(summary = "Get all posts")
    public ResponseEntity<List<UserResponse>> getAll() {
        return ResponseEntity.ok(userService.getAll());
    }*/

    @GetMapping("/{id}")
    @Operation(summary = "Get post by ID")
    public ResponseEntity<PostResponse> get(@PathVariable Long id) {
        return ResponseEntity.ok(postService.get(id));
    }

    @PostMapping
    @Operation(summary = "Create post")
    public ResponseEntity<PostResponse> create(@Valid @RequestBody CreatePostRequest request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(postService.create(request));
    }

    @PutMapping
    @Operation(summary = "Update post")
    public ResponseEntity<Void> update(@Valid @RequestBody UpdatePostRequest request) {
        postService.update(request);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete post")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        postService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
