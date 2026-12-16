package com.ejercicio.prueba.controllers;

import com.ejercicio.prueba.DTO.GameDTO;
import com.ejercicio.prueba.models.Game;
import com.ejercicio.prueba.services.GameService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/games")
public class GameController {

    private final GameService service;

    public GameController(GameService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Game>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Game> findById(@PathVariable int id) {
        Game game = service.findById(id);

        if (game == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(game);
    }

    @PostMapping
    public ResponseEntity<Game> save(@Valid @RequestBody GameDTO dto) {
        Game game = service.save(dto);

        return ResponseEntity.status(201).body(game);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Game> update(
            @PathVariable int id,
            @Valid @RequestBody GameDTO dto) {

        Game game = service.update(id, dto);

        if (game == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(game);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        if (service.delete(id)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}