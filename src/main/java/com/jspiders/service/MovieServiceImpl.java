package com.jspiders.service;

import com.jspiders.dao.MovieDAO;
import com.jspiders.dao.MovieDAOimpl;
import com.jspiders.dt0.MovieDto;
import com.jspiders.entity.MovieEntity;

import java.util.List;

public class MovieServiceImpl implements MovieService {
    private MovieDAOimpl movieDao = new MovieDAOimpl();

    @Override
    public void addMovie(MovieDto movieDto) {
        MovieEntity movieEntity = new MovieEntity();
        //mapping
        movieEntity.setTitle(movieDto.getTitle());
        movieEntity.setCertification(movieDto.getCertification());
        movieEntity.setLanguage(movieDto.getLanguage());
        movieEntity.setDuration(movieDto.getDuration());
        movieEntity.setStatus(movieDto.getStatus());
        movieEntity.setCreatedBy(movieDto.getCreatedBy());


        movieDao.addMovie(movieEntity);

    }

    @Override
    public MovieEntity getMovie(Long id) {
        return null;
    }

    @Override
    public List<MovieEntity> getMovies() {
        return List.of();
    }
}
