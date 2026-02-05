package com.dentaire.patient;

import com.dentaire.patient.config.AsyncSyncConfiguration;
import com.dentaire.patient.config.ElasticsearchTestConfiguration;
import com.dentaire.patient.config.ElasticsearchTestContainer;
import com.dentaire.patient.config.EmbeddedSQL;
import com.dentaire.patient.config.JacksonConfiguration;
import com.dentaire.patient.config.KafkaTestContainer;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;

/**
 * Base composite annotation for integration tests.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@SpringBootTest(
    classes = {
        PatientServiceApp.class,
        JacksonConfiguration.class,
        AsyncSyncConfiguration.class,
        com.dentaire.patient.config.JacksonHibernateConfiguration.class,
        ElasticsearchTestConfiguration.class,
    }
)
@EmbeddedSQL
@ImportTestcontainers({ ElasticsearchTestContainer.class, KafkaTestContainer.class })
public @interface IntegrationTest {}
