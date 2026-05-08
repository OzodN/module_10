package dev.ozodn.module_10.post.service;

import dev.ozodn.module_10.post.dto.CreatePostRequest;
import dev.ozodn.module_10.post.dto.PostResponse;
import dev.ozodn.module_10.post.dto.UpdatePostRequest;
import dev.ozodn.module_10.post.entity.Post;
import dev.ozodn.module_10.post.mapper.PostMapper;
import dev.ozodn.module_10.post.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final PostMapper postMapper;

    @Override
    public List<PostResponse> getAll() {
        return postRepository.findAll().stream()
                .map(postMapper::toResponse)
                .toList();
    }

    @Override
    public PostResponse get(String id) {
        return postRepository.findById(id)
                .map(postMapper::toResponse)
                .orElseThrow(() -> new RuntimeException("Post not found"));
    }

    @Override
    public PostResponse create(CreatePostRequest create) {
        System.out.println(create);
        Post post = postMapper.toEntity(create);
        System.out.println(post); // all fields of post are null. I think mapper doesn't work
        return postMapper.toResponse(postRepository.save(post));
    }

    @Override
    public void update(UpdatePostRequest request) {
        Post post = postRepository.findById(request.getId())
                .orElseThrow(() -> new RuntimeException("Post not found"));

        postMapper.updateEntity(request, post);

        postRepository.save(post);
    }

    @Override
    public void delete(String id) {
        postRepository.deleteById(id);
    }
}
