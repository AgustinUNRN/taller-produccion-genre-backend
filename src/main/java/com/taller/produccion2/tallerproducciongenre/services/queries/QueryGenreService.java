package com.taller.produccion2.tallerproducciongenre.services.queries;

import com.taller.produccion2.tallerproducciongenre.dtos.GenreDTO;
import org.bson.types.ObjectId;

import java.util.List;

public interface QueryGenreService {
    List<GenreDTO> findAll();
    GenreDTO findById(ObjectId id);
}
