package com.lauracercas.moviecards.integrationtest.repositories;

import com.lauracercas.moviecards.model.Actor;
import com.lauracercas.moviecards.repositories.ActorJPA;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.Date;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Autor: Laura Cercas Ramos
 * Proyecto: TFM Integración Continua con GitHub Actions
 * Fecha: 04/06/2024
 */
@DataJpaTest
public class ActorJPAIT {

    @Autowired
    private ActorJPA actorJPA;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    public void testSaveActor() {
        Actor actor = new Actor();
        actor.setName("actor");
        actor.setBirthDate(new Date());
        actor.setCountry("spain");

        Actor savedActor = actorJPA.save(actor);

        assertNotNull(savedActor.getId());

        Optional<Actor> foundActor = actorJPA.findById(savedActor.getId());

        assertTrue(foundActor.isPresent());
        assertEquals(savedActor, foundActor.get());
    }

    @Test
    public void testFindById() {
        Actor actor = new Actor();
        actor.setName("actor");
        actor.setBirthDate(new Date());
        Actor savedActor = actorJPA.save(actor);

        Optional<Actor> foundActor = actorJPA.findById(savedActor.getId());

        assertTrue(foundActor.isPresent());
        assertEquals(savedActor, foundActor.get());
    }

    @Test
    public void testSaveDeceasedActorPersistsDeathDate() {
        Date deathDate = new Date(1407715200000L);
        Actor actor = new Actor();
        actor.setName("Robin Williams");
        actor.setBirthDate(new Date(-582163200000L));
        actor.setDeathDate(deathDate);
        actor.setCountry("Estados Unidos");

        Actor savedActor = actorJPA.save(actor);
        // Escribe en la base de datos y vacía la caché de JPA para leer el dato real de H2
        entityManager.flush();
        entityManager.clear();

        Optional<Actor> foundActor = actorJPA.findById(savedActor.getId());

        assertTrue(foundActor.isPresent());
        assertNotNull(foundActor.get().getDeathDate());
        assertEquals(deathDate.getTime(), foundActor.get().getDeathDate().getTime());
    }

    @Test
    public void testSaveLivingActorWithoutDeathDate() {
        Actor actor = new Actor();
        actor.setName("Tom Hanks");
        actor.setBirthDate(new Date(-425433600000L));
        actor.setCountry("Estados Unidos");

        Actor savedActor = actorJPA.save(actor);
        entityManager.flush();
        entityManager.clear();

        Optional<Actor> foundActor = actorJPA.findById(savedActor.getId());

        assertTrue(foundActor.isPresent());
        assertNull(foundActor.get().getDeathDate());
    }
}
