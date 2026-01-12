package com.example.sportygroup.services;

import com.example.sportygroup.dto.ProviderBetaRequest;
import com.example.sportygroup.pojo.MessageType;
import com.example.sportygroup.pojo.Outcome;
import com.example.sportygroup.pojo.StandardFeedMessage;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Map;

@Component
public class ProviderBetaMapper {

    public StandardFeedMessage map(ProviderBetaRequest req) {

        StandardFeedMessage msg = new StandardFeedMessage();
        msg.setEventId(req.getEvent_id());
        msg.setReceivedAt(Instant.now());

        if ("ODDS".equals(req.getType())) {
            msg.setMessageType(MessageType.ODDS_CHANGE);
            msg.setOdds(Map.of(
                    Outcome.HOME, req.getOdds().get("home"),
                    Outcome.DRAW, req.getOdds().get("draw"),
                    Outcome.AWAY, req.getOdds().get("away")
            ));
        } else {
            msg.setMessageType(MessageType.BET_SETTLEMENT);
            msg.setSettlementResult(
                    Outcome.valueOf(req.getResult().toUpperCase())
            );
        }
        return msg;
    }
}
