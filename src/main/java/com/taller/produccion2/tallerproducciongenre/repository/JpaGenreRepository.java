package com.taller.produccion2.tallerproducciongenre.repository;

import com.taller.produccion2.tallerproducciongenre.entities.Genre;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;
import java.util.UUID;

public interface JpaGenreRepository extends MongoRepository<Genre, UUID> {
    //cuando se retorne UNA sola entidad, se debe retornar un Optional
   // Optional<Genre> findByName(String name);
}
