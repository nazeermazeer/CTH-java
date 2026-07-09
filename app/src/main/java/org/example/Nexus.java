package org.example;

import java.util.Map;
import java.util.List;

import org.example.model.NexusPayload;
import org.example.model.Announcements;
import org.example.model.Matches;
import org.example.model.PartsRequests;
import org.example.model.Times;
import org.example.Constants.NexusConstants;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.reactive.function.client.WebClient;


public class Nexus {

    String key;

    private final WebClient webClient =
        WebClient.builder()
            .baseUrl(NexusConstants.url)
            .build();

    private NexusPayload getPayload(String token) {
        return webClient
            .get()
            .header("Nexus-Api-Key", token)
            .retrieve()
            .bodyToMono(NexusPayload.class)
            .block();
    }

    public Nexus(String key){
        this.key = key;
    }

    public String getEventCode(){
        NexusPayload payload = this.getPayload(this.key);
        return payload.getEventKey();
    }

    public String getNowQueuing(){
        NexusPayload payload = this.getPayload(this.key);
        return payload.getNowQueuing();
    }

    
}
