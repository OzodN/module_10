package dev.ozodn.module_10.post.dto;

import lombok.*;

@Builder
public record PostResponse(Long id, String username, String email, String password, String otp){
}
