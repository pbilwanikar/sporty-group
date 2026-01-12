package com.example.sportygroup.dto;
import lombok.Getter;
import lombok.Setter;

import java.util.*;

@Getter
@Setter
public class ProviderAlphaRequest {

    private String msg_type;
    private String event_id;
    private Map<String, Double> values; // for odds
    private String outcome;             // for settlement
}
