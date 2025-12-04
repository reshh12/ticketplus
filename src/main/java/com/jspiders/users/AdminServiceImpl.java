package com.jspiders.users;

import com.jspiders.dao.MovieDAOimpl;
import com.jspiders.dt0.MovieDto;
import com.jspiders.entity.MovieEntity;
import com.jspiders.enums.MovieStatus;
import com.jspiders.service.MovieServiceImpl;

import java.util.Scanner;

public class AdminServiceImpl implements AdminService {
    @Override
    public void createMovie(MovieDto movieDto) {
        System.out.println("Admin ADD Movie");
        try {

            MovieServiceImpl movieService = new MovieServiceImpl();
            Scanner sc1 = new Scanner(System.in);
            MovieDto movieDto1 = new MovieDto();
            System.out.println("Enter Movie title : ");
            String title = sc1.next();
            movieDto1.setTitle(title);

            System.out.println("Enter Movie certiication");
            String certification = sc1.next();
           // movieDto1.setLanguage();

            System.out.println("Enter Movie language");
            String language = sc1.next();
            movieDto1.setLanguage(language);

            System.out.println("Enter Movie duration");
            Integer duration = sc1.nextInt();
            movieDto1.setDuration(duration);

            System.out.println("Enter Movie status");
            String status = sc1.next();
            movieDto1.setStatus(MovieStatus.AVAILABLE);
            movieDto1.setCreatedBy(301L);

            System.out.println();
            System.out.println("veriy movie details");
            System.out.println(movieDto1);
            System.out.println("veriy movie details");
            System.out.println();


            //movieService.addMovie(movieDto1);

            System.out.println("✅Movie created successfully");
        }
        catch (Exception ex) {
            System.err.println("❌ERROR while creating movie");
            ex.printStackTrace();
        }
    }

    public void createMovie() {
    }
}
