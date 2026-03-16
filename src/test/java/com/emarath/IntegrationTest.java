package com.emarath;

import com.emarath.config.AsyncSyncConfiguration;
import com.emarath.config.EmbeddedSQL;
import com.emarath.config.JacksonConfiguration;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Base composite annotation for integration tests.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@SpringBootTest(
    classes = {
        PuneEsamarthApp.class,
        JacksonConfiguration.class,
        AsyncSyncConfiguration.class,
        com.emarath.config.JacksonHibernateConfiguration.class,
    }
)
@EmbeddedSQL
public @interface IntegrationTest {}
