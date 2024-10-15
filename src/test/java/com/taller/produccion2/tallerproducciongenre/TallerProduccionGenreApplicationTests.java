package com.taller.produccion2.tallerproducciongenre;

import org.junit.jupiter.api.Test;
import org.springdoc.core.converters.models.MonetaryAmount;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TallerProduccionGenreApplicationTests {

    @Test
    void contextLoads() {
        MogoDBTest test =new MogoDBTest();
        test.testConnection();
    }

}
