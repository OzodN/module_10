package dev.ozodn.module_10.post.controller;

import dev.ozodn.module_10.post.dto.CreatePostRequest;
import dev.ozodn.module_10.post.dto.PostResponse;
import dev.ozodn.module_10.post.service.PostService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;

import static org.mockito.Mockito.*;

import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class PostControllerTest {

    private PostController postController;

    @Mock
    private PostService postService;


    @BeforeEach
    void setUp() {
        postController = new PostController(postService);
    }

    @Test
    void create() {
        CreatePostRequest postRequest = CreatePostRequest.builder()
                .userId("1")
                .title("Spring Boot Rest API")
                .body("Top 10 Rest Mistakes You Should Avoid.")
                .build();

        when(postService.create(postRequest))
                .thenReturn(PostResponse.builder()
                        .id("101")
                        .userId(postRequest.getUserId())
                        .title(postRequest.getTitle())
                        .body(postRequest.getTitle())
                        .createdAt(LocalDateTime.now())
                        .updatedAt(LocalDateTime.now())
                        .createdBy(postRequest.getUserId())
                        .updatedBy(postRequest.getUserId())
                        .build()

                );

        ResponseEntity<PostResponse> actual = postController.create(postRequest);

        assertNotNull(actual.getBody());
        assertEquals("101", actual.getBody().getId());

        verify(postService, times(1)).create(postRequest);
    }
}