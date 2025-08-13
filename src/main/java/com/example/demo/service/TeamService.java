package com.example.demo.service;

import com.example.demo.controller.dto.TeamCreateRequestDto;
import com.example.demo.controller.dto.TeamResponseDto;
import com.example.demo.controller.dto.TeamUpdateRequestDto;
import com.example.demo.repository.TeamRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.entity.Team;
import com.example.demo.repository.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
@Service
@RequiredArgsConstructor
public class TeamService {
    private final TeamRepository tR;
    private final UserRepository uR;

    @Transactional
    public TeamResponseDto findById(Integer id){
        Team team=tR.findById(id).orElseThrow(()->new RuntimeException(id+"<-teamid 없음"));
        return TeamResponseDto.from(team);
    }

    @Transactional
    public List<TeamResponseDto> findAll(){
        return tR.findAll()
                .stream()
                .map(TeamResponseDto::from)
                .toList();
    }

    @Transactional
    public TeamResponseDto save(TeamCreateRequestDto request){
        Team team=Team.create(
                request.getName()
        );
        Team created=tR.save(team);
        return TeamResponseDto.from(created);
    }

    @Transactional
    public TeamResponseDto update(Integer teamId, TeamUpdateRequestDto request){
        Team team=tR.findById(teamId).orElseThrow(()->new RuntimeException(teamId+"<-팀아이디없음"));
        List<User> users=request.getUserIds().stream()
                .map((id)->uR.findById(id).orElseThrow(()->new RuntimeException(id+"userId없음")))
                .toList();
        team.update(request.getName(), users);
        return TeamResponseDto.from(team);
    }

    @Transactional
    public void delete(Integer id){
        Team team=tR.findById(id).orElseThrow(()->new RuntimeException(id+"teamid없음"));
        tR.deleteById(id);
    }

}
