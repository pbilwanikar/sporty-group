package com.example.sportygroup.services;

import com.example.sportygroup.pojo.StandardFeedMessage;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Component
public class LoggingMessagePublisher implements MessagePublisher {

    private static final Logger log =
            LoggerFactory.getLogger(LoggingMessagePublisher.class);

    @Override
    public void publish(StandardFeedMessage message) {
        log.info("Publishing standardized message: {}", message);
    }
}

