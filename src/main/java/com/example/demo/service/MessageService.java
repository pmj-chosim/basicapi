package com.example.demo.service;

import com.example.demo.controller.dto.MessageCreateRequestDto;
import com.example.demo.controller.dto.MessageResponseDto;
import com.example.demo.repository.MessageRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.entity.Message;
import com.example.demo.repository.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MessageService {
    private final UserRepository uR;
    private final MessageRepository mR;

    @Transactional
    public MessageResponseDto save(MessageCreateRequestDto request){

        Integer userId=request.getUserId();
        User user=uR.findById(userId).orElseThrow(()->new RuntimeException(userId+"<-userId 없음"));
        Message message=Message.create(request.getContent(), user);
        Message created=mR.save(message);
        return MessageResponseDto.from(created);
    }

    @Transactional
    public void delete(Integer userId, Integer messageId) {
        User user = uR.findById(userId)
                .orElseThrow(() -> new RuntimeException(userId + " 없음"));
        Message found = user.getMessages()
                .stream()
                .filter(me -> messageId.equals(me.getId()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("댓글 존재 x"));
        user.getMessages().remove(found);
    }

}
