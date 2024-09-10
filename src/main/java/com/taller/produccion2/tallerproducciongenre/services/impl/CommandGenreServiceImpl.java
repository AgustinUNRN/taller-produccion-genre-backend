package com.taller.produccion2.tallerproducciongenre.services.impl;

import com.taller.produccion2.tallerproducciongenre.dtos.GenreDTO;
import com.taller.produccion2.tallerproducciongenre.entities.Genre;
import com.taller.produccion2.tallerproducciongenre.repository.JpaGenreRepository;
import com.taller.produccion2.tallerproducciongenre.services.CommandGenreService;
import com.taller.produccion2.tallerproducciongenre.utils.Mapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CommandGenreServiceImpl implements CommandGenreService {
    private final JpaGenreRepository repository;
    private final Mapper mapper;

    public CommandGenreServiceImpl(JpaGenreRepository repository,
                                   Mapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public void create(GenreDTO genreDTO) {

        Genre entity = mapper.convert(genreDTO);
        entity.validateIfIsValid();
        repository.save(entity);
    }

}
