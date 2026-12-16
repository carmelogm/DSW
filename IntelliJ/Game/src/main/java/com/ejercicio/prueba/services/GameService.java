package com.ejercicio.prueba.services;

import com.ejercicio.prueba.DTO.GameDTO;
import com.ejercicio.prueba.models.Game;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class GameService {

    private int nextId = 4;

    private final List<Game> games = new ArrayList<>(List.of(
            new Game(1, "Minecraft", "Sandbox"),
            new Game(2, "Fortnite", "Action"),
            new Game(3, "Elden Ring", "RPG")
    ));

    public List<Game> findAll() {
        return games;
    }

    public Game findById(int id) {
        for (Game game : games) {
            if (game.getId() == id) {
                return game;
            }
        }
        return null;
    }

    public Game save(GameDTO dto) {
        Game game = new Game(nextId++, dto.getTitle(), dto.getGenre());
        games.add(game);
        return game;
    }

    public Game update(int id, GameDTO dto) {
        Game game = findById(id);

        if (game != null) {
            game.setTitle(dto.getTitle());
            game.setGenre(dto.getGenre());
        }

        return game;
    }

    public boolean delete(int id) {
        return games.removeIf(game -> game.getId() == id);
    }
}
