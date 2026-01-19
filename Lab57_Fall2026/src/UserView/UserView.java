/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UserView;

import java.util.Scanner;
import lab_57.Controller.Controller;

/**
 *
 * @author chuong nguyen
 */
public class UserView {
    Scanner sc= new Scanner(System.in);
    public String inputUserName(){
        System.out.println("Enter your username:");
        String username=sc.nextLine();
        return username;
    }
    public String inputPassword(){
            System.out.println("Enter your password");
            String password=sc.nextLine();
            return password;
}
    public void showMenu(){
         String[] menu ={"Login","Creat new account","Exit Program"};
        for(int i=0; i< menu.length; i++){
            System.out.println(i+1+". "+menu[i]);
        }
    }
    public String inputChoice(){
        System.out.println("Enter your choice");
        String choice=sc.nextLine();
        return choice;
    }
    
    
}
