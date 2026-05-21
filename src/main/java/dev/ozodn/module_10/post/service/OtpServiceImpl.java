package dev.ozodn.module_10.post.service;

import dev.ozodn.module_10.post.entity.User;
import dev.ozodn.module_10.post.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OtpServiceImpl implements OtpService {

    private final UserRepository userRepository;

    @Override
    public void generateOtp(User user) {
        user.setOtp(UUID.randomUUID().toString());
        userRepository.save(user);
    }
}
