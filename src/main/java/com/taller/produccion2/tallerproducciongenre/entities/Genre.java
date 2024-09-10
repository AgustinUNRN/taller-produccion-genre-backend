package com.taller.produccion2.tallerproducciongenre.entities;

import lombok.experimental.SuperBuilder;
import org.springframework.data.mongodb.core.mapping.Document;

@SuperBuilder

public class Genre extends BaseEntity{
    private String name;
    public void validateIfIsValid() {

    }
}
