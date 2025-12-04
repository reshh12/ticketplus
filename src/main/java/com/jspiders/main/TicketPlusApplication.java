package com.jspiders.main;
import com.jspiders.users.AdminServiceImpl;

import java.util.Scanner;


public class TicketPlusApplication {

    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {

        System.out.println("-------Welcome to Ticket Plus Application------");
        System.out.println("Select User Type" +"\n"+
                "1.Admin\n" +
                "2.Customer\n" +
                "3.Exit");

        Integer user = scanner.nextInt();
        switch (user)
        {
            case 1 :
                System.out.println("ADMIN");
                AdminServiceImpl adminService = new AdminServiceImpl();
                System.out.println("1. ADD MOVIE \n"+"2. CREATE SHOW \n"+"Any key for exit \n");
                Integer adminOptions = scanner.nextInt();
                switch (adminOptions){
                    case 1 :
                        System.out.println("Add Movie");
                        adminService.createMovie();
                        break;
                    case 2:
                        System.out.println("Add Show");
                        break;
                    default:System.exit(0
                break;
                case 2 :
                    System.out.println("CUSTOMER");
                    break;
                    default :System.exit(0);
        }
        System.out.println("---Thankyou visit again-----");
    }
}
