package dev.ozodn.module_10;

import dev.ozodn.module_10.post.JPHService;
import dev.ozodn.module_10.post.Post;
import dev.ozodn.module_10.post.PostRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;

import java.util.List;

@SpringBootApplication
@Slf4j
public class Module10Application {

    public static void main(String[] args) {
        SpringApplication.run(Module10Application.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(JPHService jphService, PostRepository repository) {
        return args -> {
            List<Post> posts = jphService.getAllPosts();

            repository.saveAll(posts);

            log.info("Posts saved to database {}", posts.size());
        };
    }

    @Bean
    public RestClient restClient() {
        return RestClient.builder()
                .baseUrl("https://jsonplaceholder.typicode.com")
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }
}
