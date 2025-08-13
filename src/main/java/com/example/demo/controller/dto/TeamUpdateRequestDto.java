package com.example.demo.controller.dto;

import com.example.demo.repository.entity.User;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class TeamUpdateRequestDto {
    private Integer id;
    private String name;
    private List<Integer> userIds;
}
