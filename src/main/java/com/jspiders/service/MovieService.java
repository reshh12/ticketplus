package com.jspiders.service;

import com.jspiders.dt0.MovieDto;
import com.jspiders.entity.MovieEntity;

import java.util.List;

public interface MovieService {
    void addMovie(MovieDto movieDto);
    MovieEntity getMovie(Long id);
    List<MovieEntity> getMovies();
}
