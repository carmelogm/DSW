package com.ejercicio.prueba.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class GameDTO {

    @NotBlank
    @Size(min = 5, max = 15)
    private String title;

    @NotBlank
    @Size(min = 2, max = 12)
    private String genre;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }
}
