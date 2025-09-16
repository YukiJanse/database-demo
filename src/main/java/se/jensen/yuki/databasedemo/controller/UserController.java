package se.jensen.yuki.databasedemo.controller;

import org.springframework.web.bind.annotation.*;
import se.jensen.yuki.databasedemo.model.User;
import se.jensen.yuki.databasedemo.repository.UserRepository;

@RestController
@RequestMapping("/users")
public class UserController {
    private UserRepository repository;

    public UserController(UserRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        System.out.println(user.getUsername());
        System.out.println(user.getPassword());
        System.out.println(user.getEmail());
        return repository.save(user);
    }

    @GetMapping("/{username}")
    public User getUser(@PathVariable String username) {
        return repository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
