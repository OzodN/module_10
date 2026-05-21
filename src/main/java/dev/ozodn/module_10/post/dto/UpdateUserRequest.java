package dev.ozodn.module_10.post.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Builder
public record UpdateUserRequest (@NotNull Long id, String username, String email) {
}
