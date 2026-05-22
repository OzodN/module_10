package dev.ozodn.module_10.post.service;

import dev.ozodn.module_10.post.dto.CreatePostRequest;
import dev.ozodn.module_10.post.entity.Post;

public interface UserService {

/*    List<UserResponse> getAll();

    UserResponse get(String id);*/

    Post create(CreatePostRequest create);

/*    void update(UpdatePostRequest update);

    void delete(String id);*/
}
