package dev.ozodn.module_10.post.repository;

import dev.ozodn.module_10.post.entity.Post;
import dev.ozodn.module_10.post.entity.Post;
import dev.ozodn.module_10.post.mapper.PostMapper;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.test.context.TestPropertySource;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class PostRepositoryTest {

    @Autowired
    private PostRepository postRepository;

    @BeforeEach
    void setUp() {
    }

    @Test
    void saveTest() {
        Post post = Post.builder()
                .userId("1")
                .title("Spring Boot Rest API")
                .body("Top 10 Rest Mistakes You Should Avoid.")
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .createdBy("1")
                .updatedBy("1")
                .build();

        Post actual = postRepository.save(post);

        assertEquals("1", actual.getUserId());
    }
}