package dev.ozodn.module_10;

import dev.ozodn.module_10.post.entity.Post;
import dev.ozodn.module_10.post.repository.PostRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.client.RestClient;

import java.net.URI;
import java.util.List;
import java.util.concurrent.TimeUnit;

@SpringBootApplication
@EnableAsync
@EnableCaching
@EnableScheduling
@Slf4j
public class Module10Application {
    public static void main(String[] args) {
        SpringApplication.run(Module10Application.class, args);
    }

    @Bean
    ApplicationRunner applicationRunner(RestClient restClient, PostRepository postRepository) {
        return args -> {
            List<Post> posts = restClient.get()
                    .uri("/posts")
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });

            assert posts != null;

            postRepository.saveAll(posts);

            log.info("Posts successfully saved : {}", posts.size());
        };
    }

    @Bean
    public RestClient restClient() {
        return RestClient.builder()
                .baseUrl(URI.create("https://jsonplaceholder.typicode.com"))
                .build();
    }

    // expiration time of cache
    @CacheEvict(value = "posts", allEntries = true)
    @Scheduled(initialDelay = 5, fixedDelay = 10, timeUnit = TimeUnit.SECONDS)
    public void cleanUpCache() {
        log.info("Cache is flushing");
    }
}
