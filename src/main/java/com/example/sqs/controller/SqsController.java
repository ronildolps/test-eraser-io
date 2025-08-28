package com.example.sqs.controller;

import com.example.sqs.service.SqsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import software.amazon.awssdk.services.sqs.model.Message;
import java.util.List;

@RestController
@RequestMapping("/sqs")
public class SqsController {
    @Autowired
    private SqsService sqsService;

    @GetMapping("/receive")
    public List<Message> receiveMessages() {
        return sqsService.receiveMessages();
    }
}
