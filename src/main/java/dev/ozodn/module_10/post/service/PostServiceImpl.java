package dev.ozodn.module_10.post.service;

import dev.ozodn.module_10.post.dto.CreatePostRequest;
import dev.ozodn.module_10.post.dto.PostResponse;
import dev.ozodn.module_10.post.dto.UpdatePostRequest;
import dev.ozodn.module_10.post.entity.Post;
import dev.ozodn.module_10.post.mapper.PostMapper;
import dev.ozodn.module_10.post.repository.PostRepository;
import jakarta.transaction.Transactional;
import lombok.SneakyThrows;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final PostMapper postMapper;

//    private final CacheManager cacheManager;
    private final Cache cache;

    public PostServiceImpl(PostRepository postRepository, PostMapper postMapper, CacheManager cacheManager) {
        this.postRepository = postRepository;
        this.postMapper = postMapper;
//        this.cacheManager = cacheManager;
        this.cache = cacheManager.getCache("posts");;
    }


/*    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll().stream()
                .map(postMapper::toResponse)
                .toList();
    }*/

    @Override
    @SneakyThrows
    public PostResponse get(Long id) {
        Post cachedPost = cache.get(id, Post.class);

        //return Post that is in cache
        if (cachedPost != null) return postMapper.toResponse(cachedPost);

        // find Post in DB
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        TimeUnit.SECONDS.sleep(2);

        // save Post to cache
        cache.put(id, post);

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
    public void update(UpdatePostRequest request) {
        Post post = postRepository.findById(request.id())
                .orElseThrow(() -> new RuntimeException("Post not found"));

        postMapper.updateEntity(request, post);

        postRepository.save(post);

        cache.put(request.id(), post);
    }

    @Override
    public void delete(Long id) {
        postRepository.deleteById(id);
        cache.evict(id);
    }
}
