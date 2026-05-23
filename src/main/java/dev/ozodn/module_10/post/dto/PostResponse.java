package dev.ozodn.module_10.post.dto;

import lombok.*;

@Builder
public record PostResponse(Long id, Long userId, String title, String body){
}
