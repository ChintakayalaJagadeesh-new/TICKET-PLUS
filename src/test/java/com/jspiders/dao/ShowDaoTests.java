package com.jspiders.dao;

import com.jspiders.entity.AuditoriumEntity;
import com.jspiders.entity.MovieEntity;
import com.jspiders.entity.ShowEntity;
import com.jspiders.enums.MovieStatus;
import com.jspiders.enums.ShowStatus;

import java.time.LocalDate;

public class ShowDaoTests {
    public static void main(String[] args) {
        testAddShow();
    }
    public static void testAddShow()
    {
        System.out.println("Testing ADD Show");
        try {
            ShowDaoimpl showDaoimpl = new ShowDaoimpl();
            ShowEntity showEntity = new ShowEntity();
            AuditoriumDaoimpl auditoriumDaoimpl = new AuditoriumDaoimpl();
            MovieDaoimpl movieDaoimpl = new MovieDaoimpl();
            showEntity.setShowTime(LocalDate.now());
            showEntity.setEndTime(LocalDate.now());
            showEntity.setStatus(ShowStatus.OPEN);
            AuditoriumEntity auditoriumEntity = auditoriumDaoimpl.getAuditoriumDao(1l);
            showEntity.setAuditorium(auditoriumEntity);//link audi to show

            MovieEntity movieEntity = movieDaoimpl.getMovieDao(1l);
            showEntity.setMovie(movieEntity);//link movie to show

            showDaoimpl.addShowDao(showEntity);
            System.out.println("✅ADD Show Test PASSED");
        }
        catch (Exception ex) {
            System.err.println("❌ADD Show Test FAILED");
            ex.printStackTrace();
        }
    }
}
