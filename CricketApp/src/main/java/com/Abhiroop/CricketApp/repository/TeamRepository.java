package com.Abhiroop.CricketApp.repository;

import com.Abhiroop.CricketApp.model.Team;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeamRepository extends JpaRepository<Team, Long> {
}