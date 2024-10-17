package com.taller.produccion2.tallerproducciongenre.dtos;

import org.bson.types.ObjectId;

import java.util.UUID;

public record GenreDTO(
    String id,
    String name,
    String description

) {
}
