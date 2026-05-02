package com.Abhiroop.CricketApp.repository;

import com.Abhiroop.CricketApp.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface PlayerRepository extends JpaRepository<Player, Long> {

    @Query("SELECT p.name as playerName, p.role as role, t.name as teamName FROM Player p INNER JOIN p.team t")
    List<PlayerTeamDTO> getPlayersWithTeamNames();
}
