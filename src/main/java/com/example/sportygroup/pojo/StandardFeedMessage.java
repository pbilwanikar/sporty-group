package com.example.sportygroup.pojo;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.Map;


@Getter
@Setter
public class StandardFeedMessage {

    private MessageType messageType;
    private String eventId;
    private Map<Outcome, Double> odds;   // only for ODDS_CHANGE
    private Outcome settlementResult;    // only for BET_SETTLEMENT
    private Instant receivedAt;


    @Override
    public String toString() {
        return "StandardFeedMessage{" +
                "messageType=" + messageType +
                ", eventId='" + eventId + '\'' +
                ", odds=" + odds +
                ", settlementResult=" + settlementResult +
                ", receivedAt=" + receivedAt +
                '}';
    }


}
