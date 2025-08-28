package com.example.sqs.service;

import com.example.sqs.model.MessageEntity;
import com.example.sqs.repository.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MessageService {
    @Autowired
    private MessageRepository repository;

    public List<MessageEntity> getAll() {
        return repository.findAll();
    }
    public MessageEntity save(MessageEntity entity) {
        return repository.save(entity);
    }
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
