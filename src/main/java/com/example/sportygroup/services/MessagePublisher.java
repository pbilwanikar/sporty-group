package com.example.sportygroup.services;

import com.example.sportygroup.pojo.StandardFeedMessage;

public interface MessagePublisher {
    void publish(StandardFeedMessage message);
}
