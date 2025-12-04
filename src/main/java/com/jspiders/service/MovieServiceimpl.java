package com.jspiders.service;

import com.jspiders.dao.MovieDaoimpl;
import com.jspiders.dto.Moviedto;
import com.jspiders.entity.MovieEntity;
import com.jspiders.enums.MovieStatus;

import java.util.List;

public class MovieServiceimpl implements MovieService {

    private MovieDaoimpl  movieDao = new MovieDaoimpl();
    @Override
    public void addMovie(Moviedto movieDto) {

//        convert MovieDto to MovieEntity
        MovieEntity movieEntity = new MovieEntity();
//        mapping Movie
        movieEntity.setTitle(movieDto.getTitle());
        movieEntity.setCertification(movieDto.getCertification());
        movieEntity.setDuration(movieDto.getDuration());
        movieEntity.setLanguage(movieDto.getLanguage());
        movieEntity.setStatus(movieDto.getStatus());
        movieDao.addMovieDao(movieEntity);
    }

    @Override
    public MovieEntity getMovie(Long movieId) {
        return null;
    }

    @Override
    public List<MovieEntity> getAllMovies() {
        return List.of();
    }
}
