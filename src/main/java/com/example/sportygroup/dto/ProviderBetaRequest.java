package com.example.sportygroup.dto;
import lombok.Getter;
import lombok.Setter;

import java.util.*;


@Getter
@Setter
public class ProviderBetaRequest {

    private String type;
    private String event_id;
    private Map<String, Double> odds; // home, draw, away
    private String result;
}
