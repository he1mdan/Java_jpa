package com.example.hillel_jpa.service;

import com.example.hillel_jpa.entity.Post;
import com.example.hillel_jpa.entity.User;
import com.example.hillel_jpa.repository.PostRepository;
import com.example.hillel_jpa.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public UserService(UserRepository userRepository, PostRepository postRepository) {
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }

    @Transactional
    public User createUserWithPosts(User user, boolean throwError) {
        User savedUser = userRepository.save(user);

        if (user.getPosts() != null) {
            for (Post post : user.getPosts()) {
                post.setUser(savedUser); // Прив'язуємо пост до юзера
                postRepository.save(post);
            }
        }

        if (throwError) {
            throw new RuntimeException("Помилка! Робимо Rollback (відкат) даних...");
        }

        return savedUser;
    }

    public List<User> getUsersByName(String name) {
        return userRepository.findByName(name);
    }

    public List<User> getUsersByEmailDomain(String domain) {
        return userRepository.findByEmailEndingWith(domain);
    }

    public List<Post> getPostsByUserId(Long userId) {
        return postRepository.findByUserId(userId);
    }
}