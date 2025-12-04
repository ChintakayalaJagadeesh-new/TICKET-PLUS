package com.jspiders.service;

import com.jspiders.dto.Moviedto;
import com.jspiders.entity.MovieEntity;

import java.util.List;

public interface MovieService {
    void addMovie(Moviedto movieDto);
    MovieEntity getMovie(Long movieId);
    List<MovieEntity> getAllMovies();

}
