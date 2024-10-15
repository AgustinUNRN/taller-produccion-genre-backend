package com.taller.produccion2.tallerproducciongenre;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.mongodb.core.MongoTemplate;

@SpringBootTest
public class MogoDBTest {

    @Autowired
    private MongoTemplate mongoTemplate;
    @Test
    public void testConnection() {
        System.out.println("MongoDB Database Name: " + mongoTemplate.getDb().getName());
    }
}
