package com.lauracercas.moviecards.integrationtest.service;

import com.lauracercas.moviecards.model.Actor;
import com.lauracercas.moviecards.service.actor.ActorServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestTemplate;

import java.time.Instant;
import java.util.Date;
import java.util.List;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.endsWith;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.content;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

/**
 * Prueba de integración entre ActorServiceImpl, RestTemplate y la conversión JSON (Jackson),
 * simulando el servicio moviecards-service con MockRestServiceServer.
 */
class ActorServiceIT {

    private ActorServiceImpl sut;
    private MockRestServiceServer server;

    @BeforeEach
    void setUp() {
        RestTemplate template = new RestTemplate();
        server = MockRestServiceServer.bindTo(template).build();
        sut = new ActorServiceImpl();
        ReflectionTestUtils.setField(sut, "template", template);
    }

    @Test
    void shouldSendDeathDateInJsonWhenCreatingActor() {
        server.expect(requestTo(endsWith("/actors")))
                .andExpect(method(HttpMethod.POST))
                .andExpect(content().string(containsString("\"deathDate\"")))
                .andRespond(withSuccess());

        Actor actor = new Actor();
        actor.setName("Robin Williams");
        actor.setDeathDate(Date.from(Instant.parse("2014-08-11T00:00:00Z")));

        sut.save(actor);

        server.verify();
    }

    @Test
    void shouldReadDeathDateFromServiceJson() {
        String json = "[{\"id\":1,\"name\":\"Robin Williams\","
                + "\"birthDate\":\"1951-07-21T00:00:00.000+00:00\","
                + "\"deathDate\":\"2014-08-11T00:00:00.000+00:00\","
                + "\"country\":\"Estados Unidos\",\"movies\":[]},"
                + "{\"id\":2,\"name\":\"Tom Hanks\","
                + "\"birthDate\":\"1956-07-09T00:00:00.000+00:00\","
                + "\"deathDate\":null,\"country\":\"Estados Unidos\",\"movies\":[]}]";

        server.expect(requestTo(endsWith("/actors")))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withSuccess(json, MediaType.APPLICATION_JSON));

        List<Actor> actors = sut.getAllActors();

        server.verify();
        assertEquals(2, actors.size());
        assertEquals(Instant.parse("2014-08-11T00:00:00Z").toEpochMilli(),
                actors.get(0).getDeathDate().getTime());
        assertNull(actors.get(1).getDeathDate());
    }
}
