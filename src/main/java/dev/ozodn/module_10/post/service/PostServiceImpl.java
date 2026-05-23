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
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final PostMapper postMapper;

    private final ConcurrentHashMap<Long, Post> postsCache = new ConcurrentHashMap<>();

/*    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll().stream()
                .map(postMapper::toResponse)
                .toList();
    }*/

    @Override
    @SneakyThrows
    public PostResponse get(Long id) {
        Post cachedPost = postsCache.get(id);
        if (cachedPost != null) {
            //return Post that is in cache
            return postMapper.toResponse(cachedPost);
        }

        // find Post in DB
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        TimeUnit.SECONDS.sleep(2);

        // save Post to cache
        postsCache.put(id, post);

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

        postsCache.put(request.id(), post);
    }

    @Override
    public void delete(Long id) {
        postsCache.remove(id);
        postRepository.deleteById(id);
    }
}
