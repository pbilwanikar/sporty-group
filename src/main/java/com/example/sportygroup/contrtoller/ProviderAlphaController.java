package com.example.sportygroup.contrtoller;

import com.example.sportygroup.dto.ProviderAlphaRequest;
import com.example.sportygroup.services.MessagePublisher;
import com.example.sportygroup.services.ProviderAlphaMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/provider-alpha")
public class ProviderAlphaController {

    private final ProviderAlphaMapper mapper;
    private final MessagePublisher publisher;

    public ProviderAlphaController(ProviderAlphaMapper mapper,
                                   MessagePublisher publisher) {
        this.mapper = mapper;
        this.publisher = publisher;
    }

    @PostMapping("/feed")
    public ResponseEntity<Void> ingest(@RequestBody ProviderAlphaRequest request) {
        publisher.publish(mapper.map(request));
        return ResponseEntity.ok().build();
    }
}


