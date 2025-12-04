package com.jspiders.dao;

import com.jspiders.entity.AuditoriumEntity;
import com.jspiders.entity.MovieEntity;
import com.jspiders.enums.MovieStatus;

public class AuditoriumDaoTests {
    public static void main(String[] args) {
        testAddAuditoriumD();
    }
    public static void testAddAuditoriumD()
    {
        System.out.println("Testing ADD Auditorium");
        try {
            AuditoriumDaoimpl auditoriumDaoimpl = new AuditoriumDaoimpl();
            AuditoriumEntity auditoriumEntity = new AuditoriumEntity();
            auditoriumEntity.setAudiName("Audi1");
            auditoriumEntity.setSeatRows(30);
            auditoriumEntity.setSeatCols(30);
            auditoriumDaoimpl.addAuditoriumDao(auditoriumEntity);
            System.out.println("✅ADD Auditorium Test PASSED");
        }
        catch (Exception ex) {
            System.err.println("❌ADD Auditorium Test FAILED");
            ex.printStackTrace();
        }
    }
}
