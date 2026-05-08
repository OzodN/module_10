package dev.ozodn.module_10.post.service;

import dev.ozodn.module_10.post.dto.CreatePostRequest;
import dev.ozodn.module_10.post.dto.PostResponse;
import dev.ozodn.module_10.post.dto.UpdatePostRequest;
import dev.ozodn.module_10.post.entity.Post;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface PostService {

    List<PostResponse> getAll();

    PostResponse get(String id);

    PostResponse create(CreatePostRequest create);

    void update(UpdatePostRequest update);

    void delete(String id);
}
