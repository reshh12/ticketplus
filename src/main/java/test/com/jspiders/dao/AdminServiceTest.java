package test.com.jspiders.dao;

import com.jspiders.users.AdminService;
import com.jspiders.users.AdminServiceImpl;

public class AdminServiceTest {
    public static void main(String[] args) {
        createMovieTest();
    }

    private static void createMovieTest() {
        System.out.println("Testing add movie");
        try{
            AdminServiceImpl adminService = new AdminServiceImpl();
            adminService.createMovie();
            System.out.println("Movie created successfully");
        }
        catch(Exception ex){
            System.out.println("admin create movie test failed");
            ex.printStackTrace();
        }
    }
}
