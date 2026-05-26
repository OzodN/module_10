package dev.ozodn.module_10.post.service;

import dev.ozodn.module_10.post.dto.CreatePostRequest;
import dev.ozodn.module_10.post.dto.PostResponse;
import dev.ozodn.module_10.post.dto.UpdatePostRequest;

import java.util.List;

public interface PostService {

    List<PostResponse> getAll();

    PostResponse get(Long id);

    PostResponse create(CreatePostRequest create);

    PostResponse update(UpdatePostRequest update);

    void delete(Long id);
}
