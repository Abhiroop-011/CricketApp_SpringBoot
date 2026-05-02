package com.Abhiroop.CricketApp.service;

import com.Abhiroop.CricketApp.model.Player;
import com.Abhiroop.CricketApp.repository.PlayerRepository;
import com.Abhiroop.CricketApp.repository.PlayerTeamDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PlayerService {

    @Autowired
    private PlayerRepository playerRepository;

    public List<Player> getAllPlayers() {
        return playerRepository.findAll();
    }

    public List<PlayerTeamDTO> getPlayerTeamJoin() {
        return playerRepository.getPlayersWithTeamNames();
    }

    public Player savePlayer(Player player) {
        return playerRepository.save(player);
    }

    public Player getPlayerById(Long id) {
        return playerRepository.findById(id).orElse(null);
    }
}
