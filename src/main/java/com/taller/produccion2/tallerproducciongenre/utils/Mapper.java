package com.taller.produccion2.tallerproducciongenre.utils;

import com.taller.produccion2.tallerproducciongenre.dtos.GenreDTO;
import com.taller.produccion2.tallerproducciongenre.domains.entities.Genre;
import org.bson.types.ObjectId;

@org.mapstruct.Mapper(componentModel = "spring")
public interface Mapper {
    GenreDTO convert(Genre genreDTO);
    Genre convert(GenreDTO genre);

    default String convert(ObjectId id){
        return id.toHexString();
    }default ObjectId convert(String id){
        return id == null? null : new ObjectId(id);
    }
}
