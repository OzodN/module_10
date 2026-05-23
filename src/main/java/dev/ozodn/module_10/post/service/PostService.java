package dev.ozodn.module_10.post.service;

import dev.ozodn.module_10.post.dto.CreatePostRequest;
import dev.ozodn.module_10.post.dto.PostResponse;
import dev.ozodn.module_10.post.dto.UpdatePostRequest;

public interface PostService {

//    List<UserResponse> getAll();

    PostResponse get(Long id);

    PostResponse create(CreatePostRequest create);

    void update(UpdatePostRequest update);

    void delete(Long id);
}
