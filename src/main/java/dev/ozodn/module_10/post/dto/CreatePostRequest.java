package dev.ozodn.module_10.post.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class CreatePostRequest {
    private String userId;
    private String title;
    private String body;
}
