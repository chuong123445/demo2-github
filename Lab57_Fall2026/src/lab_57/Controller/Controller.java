/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab_57.Controller;

/**
 *
 * @author chuong nguyen
 */
import UserView.UserView;
import java.io.IOException;
import java.util.*;
import lab_57.Model.UserList;

public class Controller {

    /**
     * @param args the command line arguments
     */
    private UserList userlist;
    private UserView view;
    Scanner sc = new Scanner(System.in);

    public Controller() {
        this.userlist = new UserList();
        this.view = new UserView();
    }

    

    public void Start() {
        try {
                                   userlist.loadFromFile() ;

            while (true) {
                view.showMenu();
                int choice;
                try {
                                    choice = Integer.parseInt(view.inputChoice());

                } catch (Exception e) {
                    System.out.println("You need to input the option(1-3)!");
                    continue;
                }
                switch (choice) {
                    case 1:
                        login();
                        break;
                    case 2:
                        creatAccount();
                        break;
                    case 3:
                        exitProgram();
                        return;
                    default:
                        System.out.println("Invalid options!");

                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage()+"-Start-Controller");
        }

    }

    public void login() {
        try {
            String username = view.inputUserName();
            String password = view.inputPassword();
            if (userlist.login(username, password)) {
                System.out.println("Login successfully!");
                System.exit(0);
            }
            else{
                System.out.println("Login fail");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage() +"-login-Controller");
        }

    }

    
    public void creatAccount() {
        try {
             String username = view.inputUserName();
        String password = view.inputPassword();
        if (userlist.creatNewUser(username, password)) {
            System.out.println("Creat succesfully!");
        }
        } catch (Exception e) {
                        System.out.println(e.getMessage() +"-creat account-Controller");

        }
       

    }
    public void exitProgram() throws IOException{
        userlist.saveToFile();
    }

}
