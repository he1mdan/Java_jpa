package com.example.hillel_jpa.controller;

import com.example.hillel_jpa.entity.Post;
import com.example.hillel_jpa.entity.User;
import com.example.hillel_jpa.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public User createUser(@RequestBody User user, @RequestParam(defaultValue = "false") boolean error) {
        return userService.createUserWithPosts(user, error);
    }

    @GetMapping("/search/name")
    public List<User> getUsersByName(@RequestParam String name) {
        return userService.getUsersByName(name);
    }

    @GetMapping("/search/domain")
    public List<User> getUsersByDomain(@RequestParam String domain) {
        return userService.getUsersByEmailDomain(domain);
    }

    @GetMapping("/{id}/posts")
    public List<Post> getUserPosts(@PathVariable Long id) {
        return userService.getPostsByUserId(id);
    }
}