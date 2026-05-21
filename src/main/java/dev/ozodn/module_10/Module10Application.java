package dev.ozodn.module_10;

import dev.ozodn.module_10.post.service.CacheService;
import dev.ozodn.module_10.post.service.MailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import java.util.concurrent.TimeUnit;

@SpringBootApplication
@EnableAsync
@EnableScheduling
@RequiredArgsConstructor
@Slf4j
public class Module10Application {

    private final CacheService cacheService;
    private final MailService mailService;

    public static void main(String[] args) {
        SpringApplication.run(Module10Application.class, args);
    }

    @Scheduled(initialDelay = 5, fixedDelay = 60, timeUnit = TimeUnit.SECONDS)
    public void sendCachedVerificationMails() {
        if (!mailService.isSMTPActive()) {
            log.warn("SMTP server is off!");
            return;
        }

        var cache = cacheService.getCache();

        cache.forEach((k, v) -> {
            mailService.sendVerificationMail(v);
            cache.remove(k);
        });
    }

}
