package com.example.demo.controller.dto;

import com.example.demo.repository.entity.Team;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class TeamResponseDto {
    private Integer id;
    private String name;

    public static TeamResponseDto from(Team entity){
         return new TeamResponseDto(
                entity.getId(), entity.getName()
        );
    }
}
