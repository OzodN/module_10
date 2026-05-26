package dev.ozodn.module_10.post.service;

import dev.ozodn.module_10.post.dto.CreatePostRequest;
import dev.ozodn.module_10.post.dto.PostResponse;
import dev.ozodn.module_10.post.dto.UpdatePostRequest;
import dev.ozodn.module_10.post.entity.Post;
import dev.ozodn.module_10.post.mapper.PostMapper;
import dev.ozodn.module_10.post.repository.PostRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final PostMapper postMapper;

    @Override
    @Cacheable(value = "posts", key = "#root.methodName") // not recommended to cache the collections in prod
    public List<PostResponse> getAll() {
        return postRepository.findAll().stream()
                .map(postMapper::toResponse)
                .toList();
    }

    @Override
    @SneakyThrows
    @Cacheable(value = "posts", key = "#id")
    public PostResponse get(Long id) {
        // find Post in DB
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        TimeUnit.SECONDS.sleep(2);

        return postMapper.toResponse(post);
    }

    @Override
    @Transactional
    public PostResponse create(CreatePostRequest request) {
        Post entity = postMapper.toEntity(request);
        Post post = postRepository.save(entity);
        return postMapper.toResponse(post);
    }

    @Override
    @CachePut(value = "posts", key = "#request.id()")
    public PostResponse update(UpdatePostRequest request) {
        Post post = postRepository.findById(request.id())
                .orElseThrow(() -> new RuntimeException("Post not found"));

        postMapper.updateEntity(request, post);

        postRepository.save(post);

        return postMapper.toResponse(post);
    }

    @Override
    @CacheEvict(value = "posts", key = "#id")
    public void delete(Long id) {
        postRepository.deleteById(id);
    }
}
