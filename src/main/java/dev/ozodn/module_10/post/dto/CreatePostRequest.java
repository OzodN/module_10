package dev.ozodn.module_10.post.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreatePostRequest {
    private String userId;
    private String title;
    private String body;
}
