package com.Abhiroop.CricketApp.controller;

import com.Abhiroop.CricketApp.model.Player;
import com.Abhiroop.CricketApp.repository.TeamRepository;
import com.Abhiroop.CricketApp.service.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/players")
public class CricketController {

    @Autowired
    private PlayerService playerService;

    @Autowired
    private TeamRepository teamRepository;

    @GetMapping
    public String listPlayers(Model model) {
        model.addAttribute("playersWithTeams", playerService.getPlayerTeamJoin());
        model.addAttribute("allPlayers", playerService.getAllPlayers());
        return "player-list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("player", new Player());
        model.addAttribute("teams", teamRepository.findAll());
        return "player-form";
    }

    @PostMapping("/save")
    public String savePlayer(@ModelAttribute("player") Player player) {
        playerService.savePlayer(player);
        return "redirect:/players";
    }

    @GetMapping("/edit/{id}")
    public String showUpdateForm(@PathVariable("id") Long id, Model model) {
        Player player = playerService.getPlayerById(id);
        model.addAttribute("player", player);
        model.addAttribute("teams", teamRepository.findAll());
        return "player-form";
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ModelAndView handleConstraintViolation(DataIntegrityViolationException ex) {
        ModelAndView mav = new ModelAndView("error-page");
        mav.addObject("errorMessage", "Database error: Ensure all fields are filled correctly and relationships are valid.");
        return mav;
    }
}
