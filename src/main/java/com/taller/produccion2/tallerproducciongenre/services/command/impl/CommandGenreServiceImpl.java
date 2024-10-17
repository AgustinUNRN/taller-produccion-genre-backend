package com.taller.produccion2.tallerproducciongenre.services.command.impl;

import com.taller.produccion2.tallerproducciongenre.dtos.GenreDTO;
import com.taller.produccion2.tallerproducciongenre.exceptions.GenreNotFoundException;
import com.taller.produccion2.tallerproducciongenre.exceptions.NameAlreadyExistException;
import com.taller.produccion2.tallerproducciongenre.repository.JpaGenreRepository;
import com.taller.produccion2.tallerproducciongenre.services.command.CommandGenreService;
import com.taller.produccion2.tallerproducciongenre.utils.Mapper;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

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
        if(repository.existsByName(genreDTO.name())) {
            throw new NameAlreadyExistException();
        }
        var entity = mapper.convert(genreDTO);
        entity.validate();
        repository.save(entity);
    }
    
    @Override
    public void update(GenreDTO genreDTO) {
        var entityInDb = repository.findById(new ObjectId(genreDTO.id())).orElseThrow();
        var entity = mapper.convert(genreDTO);
        entityInDb.updateWith(entity);
        this.repository.save(entityInDb);
    }

    @Override
    public void delete(ObjectId id) {
        if(!repository.existsById(id)) {
            throw new GenreNotFoundException();
        }
        repository.deleteById(id);
    }

}
