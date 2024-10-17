package com.taller.produccion2.tallerproducciongenre.services.queries.impl;

import com.taller.produccion2.tallerproducciongenre.dtos.GenreDTO;
import com.taller.produccion2.tallerproducciongenre.repository.JpaGenreRepository;
import com.taller.produccion2.tallerproducciongenre.services.queries.QueryGenreService;
import com.taller.produccion2.tallerproducciongenre.utils.Mapper;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class QueryGenreServiceImpl implements QueryGenreService {
    private final JpaGenreRepository repository;
    private final Mapper mapper;

    public QueryGenreServiceImpl(JpaGenreRepository repository, Mapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<GenreDTO> findAll() {
        return repository.findAll().stream().map(mapper::convert).toList();
    }

    @Override
    public GenreDTO findById(ObjectId id) {
        return repository.findById(id).map(mapper::convert).orElseThrow();
    }
}
