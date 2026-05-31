package dev.ozodn.module_10.post.controller;

import dev.ozodn.module_10.Module10Application;
import dev.ozodn.module_10.post.dto.CreatePostRequest;
import dev.ozodn.module_10.post.service.PostService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import tools.jackson.databind.ObjectMapper;

import static org.mockito.Mockito.*;

import java.net.URI;

@SpringBootTest(classes = Module10Application.class)
@AutoConfigureMockMvc
class PostControllerWithSpringBootTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private PostService postService;

    @Test
    void create() throws Exception {
        CreatePostRequest postRequest = CreatePostRequest.builder()
                .userId("1")
                .title("Spring Boot Rest API")
                .body("Top 10 Rest Mistakes You Should Avoid.")
                .build();

        mockMvc.perform(MockMvcRequestBuilders.post(URI.create("/api/posts"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(postRequest))
                )
                .andExpect(MockMvcResultMatchers.status().isCreated());

        verify(postService, times(1)).create(postRequest);
    }
}