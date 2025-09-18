package se.jensen.yuki.databasedemo.controller;

import org.springframework.web.bind.annotation.*;
import se.jensen.yuki.databasedemo.model.User;
import se.jensen.yuki.databasedemo.repository.UserRepository;
import se.jensen.yuki.databasedemo.services.MailService;

@RestController
@RequestMapping("/users")
public class UserController {
    private final MailService mailService;
    private final UserRepository repository;

    public UserController(UserRepository repository, MailService mailService) {
        this.repository = repository;
        this.mailService = mailService;
    }

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        User savedUser = repository.save(user);
        mailService.sendWelcomeEmail(
                savedUser.getEmail(),
                savedUser.getUsername(),
                savedUser.getPassword()
        );
        return savedUser;
    }

    @GetMapping("/{username}")
    public User getUser(@PathVariable String username) {
        return repository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
