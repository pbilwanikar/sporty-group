package com.example.sportygroup.contrtoller;

import com.example.sportygroup.dto.ProviderBetaRequest;
import com.example.sportygroup.services.MessagePublisher;
import com.example.sportygroup.services.ProviderBetaMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/provider-beta")
public class ProviderBetaController {

    private final ProviderBetaMapper mapper;
    private final MessagePublisher publisher;

    public ProviderBetaController(ProviderBetaMapper mapper,
                                   MessagePublisher publisher) {
        this.mapper = mapper;
        this.publisher = publisher;
    }
    @PostMapping("/feed")
    public ResponseEntity<Void> ingest(@RequestBody ProviderBetaRequest request) {
        publisher.publish(mapper.map(request));
        return ResponseEntity.ok().build();
    }
}

