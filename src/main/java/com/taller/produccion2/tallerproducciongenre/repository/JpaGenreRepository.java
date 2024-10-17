package com.taller.produccion2.tallerproducciongenre.repository;

import com.taller.produccion2.tallerproducciongenre.domains.entities.Genre;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;
import java.util.UUID;

public interface JpaGenreRepository extends MongoRepository<Genre, ObjectId> {
    boolean existsByName(String name);
    Optional<Genre> findByName(String name);
}