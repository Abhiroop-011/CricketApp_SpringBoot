package com.Abhiroop.CricketApp;

import com.Abhiroop.CricketApp.model.Player;
import com.Abhiroop.CricketApp.repository.PlayerRepository;
import com.Abhiroop.CricketApp.service.PlayerService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PlayerServiceTest {

    @Mock
    private PlayerRepository playerRepository;

    @InjectMocks
    private PlayerService playerService;

    @Test
    public void testGetPlayerById() {
        Player mockPlayer = new Player();
        mockPlayer.setName("Test Player");
        when(playerRepository.findById(1L)).thenReturn(Optional.of(mockPlayer));

        Player result = playerService.getPlayerById(1L);

        assertEquals("Test Player", result.getName());
        verify(playerRepository, times(1)).findById(1L);
    }

    @Test
    public void testSavePlayer() {
        Player newPlayer = new Player();
        newPlayer.setName("New Player");

        when(playerRepository.save(newPlayer)).thenReturn(newPlayer);

        Player saved = playerService.savePlayer(newPlayer);
        assertEquals("New Player", saved.getName());
    }
}