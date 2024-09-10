package com.taller.produccion2.tallerproducciongenre.dtos;

import java.util.UUID;

public record GenreDTO(
    UUID id,
    String name,
    String description

) {
}
