package dev.ozodn.module_10.post.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class MailServiceImpl implements MailService {

    private final CacheService cacheService;
    private boolean on = false;

    @Override
    public void sendVerificationMail(Map<String, Object> model) {
        if (!on) {
            log.warn("Caching MAIL MODEL : {}", model);
            cacheService.put(model);
            return;
        }

        log.info("Connecting to SMTP server");
        log.info("Sending MAIL : {}", model);
    }

    @Override
    public boolean turnOnOffSMTPServer() {
        return this.on = !this.on;
    }

    @Override
    public boolean isSMTPActive() {
        return this.on;
    }
}
