package dev.ozodn.module_10.post.service;

import dev.ozodn.module_10.post.entity.User;

public interface OtpService {
    void generateOtp(User user);
}
