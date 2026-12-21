package com.lauracercas.moviecards.unittest.service;

import com.lauracercas.moviecards.model.Movie;
import com.lauracercas.moviecards.service.movie.MovieService;
import com.lauracercas.moviecards.service.movie.MovieServiceImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.web.client.RestTemplate;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.MockitoAnnotations.openMocks;

/**
 * Autor: Laura Cercas Ramos
 * Proyecto: TFM Integración Continua con GitHub Actions
 * Fecha: 04/06/2024
 */
class MovieServiceImplTest {

    @Mock
    private RestTemplate template;

    @InjectMocks
    private MovieService sut = new MovieServiceImpl();

    private AutoCloseable closeable;

    @BeforeEach
    public void setUp() {
        closeable = openMocks(this);
    }

    @AfterEach
    void tearDown() throws Exception {
        closeable.close();
    }

    @Test
    public void shouldGetAllMovies() {
        Movie[] movies = new Movie[2];
        movies[0] = new Movie();
        movies[1] = new Movie();

        when(template.getForObject(anyString(), eq(Movie[].class))).thenReturn(movies);

        List<Movie> result = sut.getAllMovies();

        assertEquals(2, result.size());
    }

    @Test
    public void shouldGetMovieById() {
        Movie movie = new Movie();
        movie.setId(1);
        movie.setTitle("Sample Movie");

        when(template.getForObject(anyString(), eq(Movie.class))).thenReturn(movie);

        Movie result = sut.getMovieById(1);

        assertEquals(1, result.getId());
        assertEquals("Sample Movie", result.getTitle());
    }

    @Test
    public void shouldCreateNewMovieWithPost() {
        Movie movie = new Movie();
        movie.setTitle("New Movie");

        Movie result = sut.save(movie);

        verify(template).postForObject(anyString(), eq(movie), eq(String.class));
        assertEquals(0, result.getId());
        assertEquals("New Movie", result.getTitle());
    }

    @Test
    public void shouldUpdateExistingMovieWithPut() {
        Movie movie = new Movie();
        movie.setId(5);
        movie.setTitle("Updated Movie");

        Movie result = sut.save(movie);

        verify(template).put(anyString(), eq(movie));
        assertEquals(5, result.getId());
    }

}
