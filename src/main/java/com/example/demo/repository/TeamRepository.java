package com.example.demo.repository;

import com.example.demo.repository.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TeamRepository extends JpaRepository<Team, Integer> {
    Optional<Team> findById(Integer id);
    List<Team> findAll();
    Team save(Team entity);
    void deleteById(Integer id);
}
