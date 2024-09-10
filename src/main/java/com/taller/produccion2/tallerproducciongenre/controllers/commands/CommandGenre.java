package com.taller.produccion2.tallerproducciongenre.controllers.commands;

import com.taller.produccion2.tallerproducciongenre.dtos.GenreDTO;
import com.taller.produccion2.tallerproducciongenre.services.CommandGenreService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/command-genre")
public class CommandGenre {
    private final CommandGenreService service;

    public CommandGenre(CommandGenreService service) {
        this.service = service;
    }

    @PostMapping
    public void create(GenreDTO genreDTO) {
        service.create(genreDTO);
    }
}
