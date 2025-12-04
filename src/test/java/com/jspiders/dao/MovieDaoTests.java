package com.jspiders.dao;

import com.jspiders.entity.MovieEntity;
import com.jspiders.enums.MovieStatus;

import java.util.List;

public class MovieDaoTests {

    public static void main(String[] args) {
//        testAddMovie();
//        testMovieDaoByStatus();
        testGetMovieByTitle();
    }

    public static void testAddMovie()
    {
        System.out.println("Testing ADD Movie");
        try {
            MovieDaoimpl movieDaoimpl = new MovieDaoimpl();
            MovieEntity movieEntity = new MovieEntity();
            movieEntity.setTitle("Movie-1");
            movieEntity.setCertification("U");
            movieEntity.setDuration(120);
            movieEntity.setLanguage("ENG");
            movieEntity.setStatus(MovieStatus.AVALIABLE);
            movieDaoimpl.addMovieDao(movieEntity);
            System.out.println("✅ADD MOVIE Test PASSED");
        }
        catch (Exception ex) {
            System.err.println("❌ADD MOVIE Test FAILED");
            ex.printStackTrace();
        }
    }
    public static void testMovieDaoByStatus()
    {
        try {
            MovieDaoimpl movieDaoimpl = new MovieDaoimpl();

            List<MovieEntity> movieDaoByStatus = movieDaoimpl.getMovieDaoByStatus(MovieStatus.AVALIABLE);
            for (MovieEntity mov : movieDaoByStatus) {
                System.out.println(mov.toString());
            }
            System.out.println("✅SEARCH MOVIE Test PASSED");
        }catch (Exception ex) {
            System.err.println("❌SEARCH MOVIE Test FAILED");
            ex.printStackTrace();
        }
    }
    public static void testGetMovieByTitle()
    {
        System.out.println("Testing Get Movie By Title");
        try {

            MovieDaoimpl movieDao = new MovieDaoimpl();
            MovieEntity movieEntity = movieDao.getMovieDaoByTitle("aaa");
            System.out.println(movieEntity);

            System.out.println("✅Get Get Movie By Title Test PASSED");
        }
        catch (Exception ex) {
            System.err.println("❌Get Get Movie By Title Test FAILED");
            ex.printStackTrace();
        }
    }
}
