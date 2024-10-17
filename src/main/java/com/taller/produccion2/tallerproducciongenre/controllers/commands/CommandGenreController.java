package com.taller.produccion2.tallerproducciongenre.controllers.commands;

import com.taller.produccion2.tallerproducciongenre.dtos.GenreDTO;
import com.taller.produccion2.tallerproducciongenre.services.command.CommandGenreService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.annotation.security.RolesAllowed;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/command-genres")
@RolesAllowed({"taller-produccion-permission-genres-read"})
public class CommandGenreController {
    private final CommandGenreService service;

    public CommandGenreController(CommandGenreService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(description = "Agregar un nuevo genero", security = @SecurityRequirement(name = "bearerAuth"))
    public void create(@RequestBody GenreDTO genreDTO) {
        service.create(genreDTO);
    }

    @PutMapping
    @Operation(description = "Agregar un nuevo genero", security = @SecurityRequirement(name = "bearerAuth"))
    public void update(@RequestBody  GenreDTO genreDTO) {
        service.update(genreDTO);
    }
}
