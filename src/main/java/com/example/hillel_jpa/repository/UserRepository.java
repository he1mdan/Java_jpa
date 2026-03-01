package com.example.hillel_jpa.repository;

import com.example.hillel_jpa.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByName(String name); // Пошук за ім'ям
    List<User> findByEmailEndingWith(String domain); // Пошук за доменом
}