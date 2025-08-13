package com.example.demo.controller.dto;

import lombok.Getter;

@Getter
public class MessageCreateRequestDto {
    private String content;
    private Integer userId;
}
