package com.taller.produccion2.tallerproducciongenre.entities;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.mongodb.core.mapping.Document;

@SuperBuilder
@NoArgsConstructor
@Getter
@Document(value = "genres")
public class Genre extends BaseEntity{
    private String name;
    private String description;
    public void validateIfIsValid() {

    }
}
