package com.example.demo.repository;

import com.example.demo.repository.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepository extends JpaRepository<Message, Integer> {
    Message save(Message entity);
    void deleteById(Integer id);
}
