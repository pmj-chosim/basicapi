package com.example.demo.controller.dto;

import com.example.demo.repository.entity.Message;
import com.example.demo.repository.entity.Team;
import com.example.demo.repository.entity.User;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor
public class UserResponseDto {
    private Integer id;
    private String username;
    private String name;
    private Integer age;
    private String job;
    private String specialty;

    // 추가된 필드
    private String teamName;
    private List<String> messages;

    public static UserResponseDto from(User user) {
        UserResponseDto dto = new UserResponseDto();
        dto.id = user.getId();
        dto.username = user.getUsername();
        dto.name = user.getName();
        dto.age = user.getAge();
        dto.job = user.getJob();
        dto.specialty = user.getSpecialty();

        // 팀 정보
        Team team = user.getTeam();
        dto.teamName = (team != null) ? team.getName() : null;

        // 메시지 정보
        dto.messages = user.getMessages().stream()
                .map(Message::getContent)
                .toList();

        return dto;
    }
}