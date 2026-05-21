package dev.ozodn.module_10.post.service;

import dev.ozodn.module_10.post.dto.CreateUserRequest;
import dev.ozodn.module_10.post.dto.UserResponse;
import dev.ozodn.module_10.post.entity.User;

public interface UserService {

/*    List<UserResponse> getAll();

    UserResponse get(String id);*/

    User create(CreateUserRequest create);

/*    void update(UpdatePostRequest update);

    void delete(String id);*/
}
