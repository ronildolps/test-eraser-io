package com.example.sqs.controller;

import com.example.sqs.model.MessageEntity;
import com.example.sqs.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.sqs.service.SqsService;
import com.example.sqs.service.MessageProcessorService;
import org.springframework.web.client.RestTemplate;
import java.util.List;

@RestController
@RequestMapping("/messages")
public class MessageController {
    @Autowired
    private MessageService service;
    @Autowired
    private SqsService sqsService;
    @Autowired
    private MessageProcessorService messageProcessorService;

    @GetMapping
    public List<MessageEntity> getAll() {
        return service.getAll();
    }

    @PostMapping
    public MessageEntity create(@RequestBody MessageEntity entity) {
        MessageEntity saved = service.save(entity);
        sqsService.sendMessage(entity.getContent());
        messageProcessorService.sendToProcessor(saved);
        return saved;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
