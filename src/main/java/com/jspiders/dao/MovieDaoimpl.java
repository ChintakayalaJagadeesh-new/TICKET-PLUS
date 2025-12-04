package com.jspiders.dao;

import com.jspiders.config.DBConfig;
import com.jspiders.entity.MovieEntity;
import com.jspiders.enums.MovieStatus;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Scanner;

public class MovieDaoimpl implements MovieDao {
    public void addMovieDao(MovieEntity movieEntity)//create
    {
        System.out.println("Adding Movie");
        Session session = DBConfig.getSession();

        Transaction transaction = session.beginTransaction();

        session.persist(movieEntity);
        transaction.commit();
        session.close();
    }

    public MovieEntity getMovieDao(Long movieId)//read
    {
        System.out.println("Finding Movie by id : "+movieId);

        Session session = DBConfig.getSession();

        Transaction transaction = session.beginTransaction();

        MovieEntity movieEntity = session.find(MovieEntity.class,movieId);

        transaction.commit();

        session.close();

        return movieEntity;
    }

    public void updateMovieDao(Long movieId)//update
    {
        System.out.println("Updating Movie by id : "+movieId);
        Session session = DBConfig.getSession();
        //logics
        session.close();
    }

    public void deleteMovieDao(Long movieId)//delete
    {
        System.out.println("Deleting Movie by id : "+movieId);
        Session session = DBConfig.getSession();
        //logics
        session.close();
    }

    @Override
    public List<MovieEntity> getMovieDaoByStatus(MovieStatus status) {
        System.out.println("Finding Movie by id : "+status);

        Session session = DBConfig.getSession();

        String selectUsersByName_HQL = "FROM MovieEntity mov WHERE mov.status = :status";

        Query<MovieEntity> query = session.createQuery(selectUsersByName_HQL, MovieEntity.class);

        query.setParameter("status", status);
        List<MovieEntity> movieEntities = query.getResultList();

        Transaction transaction = session.beginTransaction();

        transaction.commit();

        session.close();
        return  movieEntities;
    }

    @Override
    public MovieEntity getMovieDaoByTitle(String title) {
        Session session = DBConfig.getSession();

        String selectMovieByTitleHql = "FROM MovieEntity mov WHERE mov.title = :title";

        Query<MovieEntity> query = session.createQuery(selectMovieByTitleHql, MovieEntity.class);

        query.setParameter("title",title);

        Transaction transaction = session.beginTransaction();

        MovieEntity movieEntity = query.uniqueResult();

        transaction.commit();

        session.close();

        return movieEntity;
    }
}