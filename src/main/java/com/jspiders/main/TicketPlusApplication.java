package com.jspiders.main;

import com.jspiders.users.AdminServiceimpl;

import java.util.Scanner;

public class TicketPlusApplication {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
//        System.out.println("Select User Type" +"\n"+
//                "1.Admin\n" +
//                "2.Customer\n" +
//                "3.Exit");
//
//        Integer user = scanner.nextInt();
//        switch (user)
//        {
//            case 1 :
//                System.out.println(
//                        "1.Add Movie\n" +
//                                "2.Create Show\n" +
//                                "3.Exit");
//                AdminServiceimpl adminService = new AdminServiceimpl();
//                Integer choice = scanner.nextInt();
//
//                switch (choice) {
//                    case 1 :  adminService.createMovie();
//                    default: break;
//                }
//                break;
//
//            default: System.exit(0);
//        }

        System.out.println();
        System.out.println("=========WELECOME TO TICKETPLUS=========");

        System.out.println("Select User Type");
        System.out.println("1. Admin \n"+"2. Customer \n"+"Any key for Exit \n");
        Integer user = scanner.nextInt();
        switch (user) {
            case 1:
                System.out.println("ADMIN");
                AdminServiceimpl  adminService = new AdminServiceimpl();
                System.out.println("1. ADD MOVIE \n"+"2. CREATE SHOW \n"+"Any key for Exit \n");
                Integer adminOptns = scanner.nextInt();
                switch (adminOptns) {
                    case 1: System.out.println("Add Movie");
                            adminService.createMovie();
                            break;
                    case 2: System.out.println("Create Show");

                }
        }
    }
}
