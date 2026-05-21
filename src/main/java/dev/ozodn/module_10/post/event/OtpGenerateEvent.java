package dev.ozodn.module_10.post.event;

import dev.ozodn.module_10.post.entity.User;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEvent;

@Getter
@RequiredArgsConstructor
public final class OtpGenerateEvent {
    private final User user;
}
