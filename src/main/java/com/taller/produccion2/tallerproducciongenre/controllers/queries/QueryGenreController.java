package com.taller.produccion2.tallerproducciongenre.controllers.queries;

import com.taller.produccion2.tallerproducciongenre.dtos.GenreDTO;
import com.taller.produccion2.tallerproducciongenre.services.queries.QueryGenreService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.annotation.security.RolesAllowed;
import org.bson.types.ObjectId;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/query-genres")
@RolesAllowed({"taller-produccion-permission-genres-read"})
public class QueryGenreController {
    private final QueryGenreService service;

    public QueryGenreController(QueryGenreService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(description = "Listar todos los generos", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<List<GenreDTO>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }@GetMapping("/{id}")
    @Operation(description = "Obtener un genero por id", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<GenreDTO> findById(@PathVariable ObjectId id) {
        return ResponseEntity.ok(service.findById(id));
    }
}
