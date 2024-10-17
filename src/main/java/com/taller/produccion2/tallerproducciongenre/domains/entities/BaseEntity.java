package com.taller.produccion2.tallerproducciongenre.domains.entities;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;

import java.util.UUID;
@Getter
@NoArgsConstructor
@SuperBuilder
public class BaseEntity {
    @Id
    private ObjectId id;
}
