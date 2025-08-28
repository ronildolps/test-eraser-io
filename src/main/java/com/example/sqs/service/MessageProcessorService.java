package com.example.sqs.service;

import com.example.sqs.model.MessageEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class MessageProcessorService {
    private final RestTemplate restTemplate = new RestTemplate();
    private final String processorUrl = "http://localhost:8081/process"; // Replace with actual URL if needed

    public void sendToProcessor(MessageEntity message) {
        restTemplate.postForObject(processorUrl, message, String.class);
    }
}
