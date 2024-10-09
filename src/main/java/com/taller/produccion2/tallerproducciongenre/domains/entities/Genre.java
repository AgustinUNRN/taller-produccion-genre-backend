package com.taller.produccion2.tallerproducciongenre.domains.entities;

import com.taller.produccion2.tallerproducciongenre.exceptions.GenreException;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Objects;

@SuperBuilder
@NoArgsConstructor
@Getter
@Document(value = "genres")
public class Genre extends BaseEntity{
    private String name;
    private String description;
    public void validateIfIsValid() {

    }

    public void validate(){
        throwExceptionIfNullOrEmpty(Objects.isNull(name) || name.isEmpty(), "El nombre es requerido");
        throwExceptionIfNullOrEmpty(Objects.isNull(description) || name.isEmpty(), "La description es requerido");
    }

    private void throwExceptionIfNullOrEmpty(boolean isInvalid, String nameIsRequired) {
        if(isInvalid){
            throw new GenreException(nameIsRequired);
        }
    }

    public void updateWith(Genre entity) {
        this.name = entity.name;
        this.description = entity.description;
    }
}
