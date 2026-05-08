package dev.ozodn.module_10.post.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class UpdatePostRequest {

    @NotBlank
    @NotNull
    private String id;

    private String title;

    private String body;
}
