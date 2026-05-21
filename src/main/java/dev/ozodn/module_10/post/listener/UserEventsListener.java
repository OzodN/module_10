package dev.ozodn.module_10.post.listener;

import dev.ozodn.module_10.post.event.MailSendEvent;
import dev.ozodn.module_10.post.event.OtpGenerateEvent;
import dev.ozodn.module_10.post.entity.User;
import dev.ozodn.module_10.post.service.MailService;
import dev.ozodn.module_10.post.service.OtpService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.util.Map;

@Component
@Slf4j
@RequiredArgsConstructor
public class UserEventsListener {

    private final OtpService otpService;
    private final MailService mailService;
    private final ApplicationEventPublisher publisher;

    @Async
    @TransactionalEventListener(
            classes = {OtpGenerateEvent.class},
            phase = TransactionPhase.AFTER_COMMIT,
            condition = "#event.user.email ne null "
    )
//    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void generateOptEventListener(OtpGenerateEvent event) throws InterruptedException {
        User user = event.getUser();
        otpService.generateOtp(user);
        log.info("Otp generated : {}", user);
        publisher.publishEvent(
                new MailSendEvent(
                        user.getId(),
                        user.getEmail(),
                        user.getOtp()
                )
        );
    }


    @EventListener(classes = {MailSendEvent.class})
    public void verificationMailSendEventListener(MailSendEvent event){
        Map<String, Object> model = Map.of(
                "id", event.getId(),
                "email", event.getEmail(),
                "otp", event.getOtp()
        );
        mailService.sendVerificationMail(model);
        log.info("Mail sent to : {}", event);
    }
}
