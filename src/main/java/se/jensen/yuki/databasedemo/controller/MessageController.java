package se.jensen.yuki.databasedemo.controller;

import org.springframework.web.bind.annotation.*;
import se.jensen.yuki.databasedemo.model.Message;
import se.jensen.yuki.databasedemo.repository.MessageRepository;

import java.util.List;

@RestController
@RequestMapping("/messages")
public class MessageController {
    private final MessageRepository repository;

    public MessageController(MessageRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Message> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public Message create(@RequestBody Message message) {
        repository.save(message);
        return message;
    }
}
