package com.jspiders.services;

import com.jspiders.users.AdminServiceimpl;

public class AdminServiceTests {
    public static void main(String[] args) {
        createMovieTest();
    }

    private static void createMovieTest() {
        System.out.println("Testing ADD Movie");
        try {

            AdminServiceimpl adminService = new AdminServiceimpl();
            adminService.createMovie();

            System.out.println("✅ADMIN - Create Movie Test PASSED");
        }
        catch (Exception ex) {
            System.err.println("❌ADMIN - Create Movie Test FAILED");
            ex.printStackTrace();
        }



    }
}
