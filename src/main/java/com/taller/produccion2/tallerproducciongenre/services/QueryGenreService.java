package com.taller.produccion2.tallerproducciongenre.services;

import com.taller.produccion2.tallerproducciongenre.dtos.GenreDTO;

import java.util.List;

public interface QueryGenreService {
    List<GenreDTO> findAll();
}
