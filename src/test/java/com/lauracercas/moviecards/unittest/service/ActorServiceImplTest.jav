package com.lauracercas.moviecards.unittest.service;

import com.lauracercas.moviecards.model.Actor;
import com.lauracercas.moviecards.service.actor.ActorService;
import com.lauracercas.moviecards.service.actor.ActorServiceImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.web.client.RestTemplate;

import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.MockitoAnnotations.openMocks;

/**
 * Autor: Laura Cercas Ramos
 * Proyecto: TFM Integración Continua con GitHub Actions
 * Fecha: 04/06/2024
 */
class ActorServiceImplTest {

    @Mock
    private RestTemplate template;

    @InjectMocks
    private ActorService sut = new ActorServiceImpl();

    private AutoCloseable closeable;

    @BeforeEach
    void setUp() {
        closeable = openMocks(this);
    }

    @AfterEach
    void tearDown() throws Exception {
        closeable.close();
    }

    @Test
    public void shouldGetAllActors() {
        Actor[] actors = new Actor[2];
        actors[0] = new Actor();
        actors[1] = new Actor();

        when(template.getForObject(anyString(), eq(Actor[].class))).thenReturn(actors);

        List<Actor> result = sut.getAllActors();

        assertEquals(2, result.size());
    }

    @Test
    public void shouldGetActorById() {
        Actor actor = new Actor();
        actor.setId(1);
        actor.setName("Sample Actor");

        when(template.getForObject(anyString(), eq(Actor.class))).thenReturn(actor);

        Actor result = sut.getActorById(1);

        assertEquals(1, result.getId());
        assertEquals("Sample Actor", result.getName());
    }

    @Test
    public void shouldCreateNewActorWithPost() {
        Actor actor = new Actor();
        actor.setName("New Actor");

        Actor result = sut.save(actor);

        verify(template).postForObject(anyString(), eq(actor), eq(String.class));
        assertEquals(0, result.getId());
        assertEquals("New Actor", result.getName());
    }

    @Test
    public void shouldUpdateExistingActorWithPut() {
        Actor actor = new Actor();
        actor.setId(5);
        actor.setName("Updated Actor");

        Actor result = sut.save(actor);

        verify(template).put(anyString(), eq(actor));
        assertEquals(5, result.getId());
    }

    @Test
    public void shouldSendDeathDateToServiceWhenCreatingActor() {
        Date deathDate = new Date(1407715200000L);
        Actor actor = new Actor();
        actor.setName("Robin Williams");
        actor.setDeathDate(deathDate);

        sut.save(actor);

        verify(template).postForObject(anyString(),
                argThat((Actor a) -> deathDate.equals(a.getDeathDate())), eq(String.class));
    }

}
