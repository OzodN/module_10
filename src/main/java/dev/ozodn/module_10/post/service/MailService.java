package dev.ozodn.module_10.post.service;

import java.util.Map;

public interface MailService {
    void sendVerificationMail(Map<String, Object> model);

    boolean turnOnOffSMTPServer();

    boolean isSMTPActive();
}
