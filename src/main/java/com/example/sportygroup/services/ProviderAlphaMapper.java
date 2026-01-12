package com.example.sportygroup.services;

import java.util.*;
import com.example.sportygroup.dto.ProviderAlphaRequest;
import com.example.sportygroup.pojo.MessageType;
import com.example.sportygroup.pojo.Outcome;
import com.example.sportygroup.pojo.StandardFeedMessage;
import org.springframework.stereotype.Component;


import java.time.Instant;

@Component
public class ProviderAlphaMapper {

    public StandardFeedMessage map(ProviderAlphaRequest req) {

        StandardFeedMessage msg = new StandardFeedMessage();
        msg.setEventId(req.getEvent_id());
        msg.setReceivedAt(Instant.now());

        if ("odds_update".equals(req.getMsg_type())) {
            msg.setMessageType(MessageType.ODDS_CHANGE);
            msg.setOdds(Map.of(
                    Outcome.HOME, req.getValues().get("1"),
                    Outcome.DRAW, req.getValues().get("X"),
                    Outcome.AWAY, req.getValues().get("2")
            ));
        } else {
            msg.setMessageType(MessageType.BET_SETTLEMENT);
            msg.setSettlementResult(mapOutcome(req.getOutcome()));
        }
        return msg;
    }

    private Outcome mapOutcome(String o) {
        return switch (o) {
            case "1" -> Outcome.HOME;
            case "X" -> Outcome.DRAW;
            case "2" -> Outcome.AWAY;
            default -> throw new IllegalArgumentException("Invalid outcome");
        };
    }
}
