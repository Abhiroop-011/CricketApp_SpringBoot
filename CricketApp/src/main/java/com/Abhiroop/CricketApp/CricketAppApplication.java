package com.Abhiroop.CricketApp;

import com.Abhiroop.CricketApp.model.Player;
import com.Abhiroop.CricketApp.model.Team;
import com.Abhiroop.CricketApp.repository.PlayerRepository;
import com.Abhiroop.CricketApp.repository.TeamRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CricketAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(CricketAppApplication.class, args);
    }

    @Bean
    public CommandLineRunner initData(TeamRepository teamRepo, PlayerRepository playerRepo) {
        return args -> {
            Team t1 = new Team(); t1.setName("Bangalore Challengers");
            Team t2 = new Team(); t2.setName("Chennai Super Kings");
            teamRepo.save(t1);
            teamRepo.save(t2);


            String[][] playerData = {
                    {"Virat", "Right-handed Batter", "1"},
                    {"Abhiroop", "Right-handed All-rounder", "1"},
                    {"Siraj", "Right-arm Fast", "1"},
                    {"Maxwell", "Batting All-rounder", "1"},
                    {"DK", "Wicketkeeper", "1"},
                    {"Dhoni", "Wicketkeeper", "2"},
                    {"Jadeja", "Left-arm Orthodox", "2"},
                    {"Ruturaj", "Right-handed Batter", "2"},
                    {"Deepak", "Right-arm Medium", "2"},
                    {"Moeen", "Off-spin All-rounder", "2"}
            };

            for (String[] data : playerData) {
                Player p = new Player();
                p.setName(data[0]);
                p.setRole(data[1]);
                p.setTeam(data[2].equals("1") ? t1 : t2);
                playerRepo.save(p);
            }
        };
    }
}