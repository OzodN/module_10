package dev.ozodn.module_10.post.event;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

@Getter
@RequiredArgsConstructor
@ToString
public final class MailSendEvent {
    private final Long id;
    private final String email;
    private final String otp;
}
