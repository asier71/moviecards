package com.lauracercas.moviecards.unittest.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.lauracercas.moviecards.model.Actor;
import com.lauracercas.moviecards.model.Movie;

public class ActorTest {

    Actor actor = new Actor();

    @Test
    void testSetGetId() {
        Integer idExample = 1;
        actor.setId(idExample);
        assertEquals(idExample, actor.getId());
    }

    @Test
    void testSetGetName() {
        String nameExample = "Sample name";
        actor.setName(nameExample);
        assertEquals(nameExample, actor.getName());
    }

    @Test
    void testSetGetBirthDate() {
        Date birthDateExample = new Date();
        actor.setBirthDate(birthDateExample);
        assertEquals(birthDateExample, actor.getBirthDate());
    }

    @Test
    void testSetGetDeathDate() {
        Date deathDateExample = new Date();
        actor.setDeathDate(deathDateExample);
        assertEquals(deathDateExample, actor.getDeathDate());
    }

    @Test
    void testDeathDateIsOptional() {
        Actor newActor = new Actor(1, "Living actor");
        assertNull(newActor.getDeathDate());
    }

    @Test
    void testEqualsAndHashCodeConsiderDeathDate() {
        Date birthDate = new Date(0);
        Date deathDate = new Date(1000000000000L);

        Actor alive = new Actor(1, "Sample name");
        alive.setBirthDate(birthDate);

        Actor deceased = new Actor(1, "Sample name");
        deceased.setBirthDate(birthDate);
        deceased.setDeathDate(deathDate);

        Actor deceasedCopy = new Actor(1, "Sample name");
        deceasedCopy.setBirthDate(birthDate);
        deceasedCopy.setDeathDate(deathDate);

        assertNotEquals(alive, deceased);
        assertEquals(deceased, deceasedCopy);
        assertEquals(deceased.hashCode(), deceasedCopy.hashCode());
    }

    @Test
    void testSetGetCountry() {
        String countryExample = "Sample country";
        actor.setCountry(countryExample);
        assertEquals(countryExample, actor.getCountry());

    }

    @Test
    void testSetGetMovies() {
        List<Movie> moviesExample = new ArrayList<Movie>();
        actor.setMovies(moviesExample);
        assertEquals(moviesExample, actor.getMovies());
    }

}
