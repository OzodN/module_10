package dev.ozodn.module_10.post.service;

import dev.ozodn.module_10.post.dto.CreatePostRequest;
import dev.ozodn.module_10.post.dto.PostResponse;
import dev.ozodn.module_10.post.entity.Post;
import dev.ozodn.module_10.post.mapper.PostMapper;
import dev.ozodn.module_10.post.repository.PostRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final PostRepository postRepository;
    private final PostMapper postMapper;

/*    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll().stream()
                .map(postMapper::toResponse)
                .toList();
    }

    @Override
    public UserResponse get(String id) {
        return userRepository.findById(id)
                .map(postMapper::toResponse)
                .orElseThrow(() -> new RuntimeException("Post not found"));
    }*/

    @Override
    @Transactional
    public PostResponse create(CreatePostRequest request) {
        Post entity = postMapper.toEntity(request);
        Post post = postRepository.save(entity);
        return postMapper.toResponse(post);
    }

/*    @Override
    public void update(UpdatePostRequest request) {
        Post post = userRepository.findById(request.getId())
                .orElseThrow(() -> new RuntimeException("Post not found"));

        postMapper.updateEntity(request, post);

        userRepository.save(post);
    }

    @Override
    public void delete(String id) {
        userRepository.deleteById(id);
    }*/
}
