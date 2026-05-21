package dev.ozodn.module_10.post.service;

import dev.ozodn.module_10.post.event.OtpGenerateEvent;
import dev.ozodn.module_10.post.dto.CreateUserRequest;
import dev.ozodn.module_10.post.entity.User;
import dev.ozodn.module_10.post.mapper.UserMapper;
import dev.ozodn.module_10.post.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final ApplicationEventPublisher publisher;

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
    public User create(CreateUserRequest request) {
        User user = userRepository.save(userMapper.toEntity(request));
        publisher.publishEvent(new OtpGenerateEvent(user));
        return user;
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
