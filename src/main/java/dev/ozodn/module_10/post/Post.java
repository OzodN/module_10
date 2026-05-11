package dev.ozodn.module_10.post;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.*;

@Entity
@Table(name = "posts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class Post {

    @Id
    private Long id;
    private Long userId;
    private String title;
    private String body;

    @Version
    private Long version;
}
