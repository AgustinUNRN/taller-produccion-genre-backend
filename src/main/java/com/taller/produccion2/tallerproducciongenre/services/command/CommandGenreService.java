package com.taller.produccion2.tallerproducciongenre.services.command;

import com.taller.produccion2.tallerproducciongenre.dtos.GenreDTO;
import org.bson.types.ObjectId;

import java.util.UUID;

public interface CommandGenreService {
    void create(GenreDTO genreDTO);
    void update(GenreDTO genreDTO);
    void delete(ObjectId id);
}
