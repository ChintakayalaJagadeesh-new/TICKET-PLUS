package com.jspiders.users;

import com.jspiders.dao.MovieDaoimpl;
import com.jspiders.dto.Moviedto;
//import com.jspiders.entity.Moviedto;
import com.jspiders.enums.MovieStatus;
import com.jspiders.service.MovieServiceimpl;

import java.util.Scanner;

public class AdminServiceimpl implements AdminService {
    @Override
    public void createMovie() {
        System.out.println("Admin ADD Movie");
        try {
            MovieServiceimpl movieService = new MovieServiceimpl();
            Moviedto movieDto = new Moviedto();

            Scanner sc = new Scanner(System.in);
            System.out.println("Enter Movie title : ");
            String title = sc.next();
            movieDto.setTitle(title);

            System.out.println("Enter Movie CertificationType : ");
            String certificationType = sc.next();
            movieDto.setCertification(certificationType);

            System.out.println("Enter Movie Duration : ");
            Integer duration = sc.nextInt();
            movieDto.setDuration(duration);

            System.out.println("Enter Movie Language : ");
            String language = sc.next();
            movieDto.setLanguage(language);

            movieDto.setStatus(MovieStatus.AVALIABLE);

            movieDto.setCreatedBy(301l);

            System.out.println();
            System.out.println("=========Verify movie details==========");
            System.out.println(movieDto);
            System.out.println("=========Verify movie details==========");
            System.out.println();

            movieService.addMovie(movieDto);

            System.out.println("✅Movie Created Successfully");
        }
        catch (Exception ex) {
            System.err.println("❌ ERROR!! While Creating Movie");
            ex.printStackTrace();
        }
    }
}
