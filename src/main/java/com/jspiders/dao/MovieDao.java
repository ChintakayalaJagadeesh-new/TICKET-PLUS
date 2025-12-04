package com.jspiders.dao;

import com.jspiders.entity.MovieEntity;
import com.jspiders.enums.MovieStatus;

import java.util.List;

public interface MovieDao {
    void addMovieDao(MovieEntity movieEntity);

    MovieEntity getMovieDao(Long movieId);

    void updateMovieDao(Long movieId);

    void deleteMovieDao(Long movieId);

    List<MovieEntity> getMovieDaoByStatus(MovieStatus status);

    MovieEntity getMovieDaoByTitle(String title);
}
