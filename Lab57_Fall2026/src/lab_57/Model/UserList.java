/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_57.Model;

/**
 *
 * @author chuong nguyen
 */
import lab_57.Model.User;
import java.io.*;
import java.util.*;

public class UserList {
private final String fileName = "user.txt";

    Map<String, User> user_list = new HashMap<>();
    public boolean loadFromFile() throws IOException {
        user_list.clear();
        File f = new File(fileName);
        if (!f.exists()) {
            System.out.println("File not found");
            return false;
        }
        BufferedReader br = new BufferedReader(new FileReader(f));
        String line;
        int i = 0;
        while ((line = br.readLine()) != null) {
            String[] w = line.split("\\s+");
            User u = new User(w[0], w[1]);
            user_list.put(w[0], u);
        }
        br.close();
        return true;
    }

    public boolean saveToFile() throws IOException {
        File f = new File(fileName);
        if (!f.exists()) {
            System.out.println("File not found");
            return false;
        }
        BufferedWriter bw = new BufferedWriter(new FileWriter(f));
  

        for (Map.Entry<String, User> entry : user_list.entrySet()) {
            User u = entry.getValue();
            bw.write(u.toString());
            bw.newLine();
        }
        bw.close();
        return true;
    }

    public boolean checkUserExist(String input_username) {
        if (user_list.containsKey(input_username)) {
            return true;
        }
        return false;
    }

    public boolean checkFormatInput(String username, String password) {
        if (username.length() < 5 || username.contains(" ")) {
            System.out.println("Username must be at least 5 characters and no spaces1!");
            return false;
        }
        if (password.length() < 6 || password.contains(" ")) {
            System.out.println("Password must be at least 6 characters and no space!");
            return false;
        }
        return true;
    }

    public boolean creatNewUser(String username, String password)  throws Exception{
        if (checkUserExist(username)) {
            System.out.println("Username exist!");
            return false;
        }
        if (!checkFormatInput(username, password)) {
            return false;
        }
        User u1 = new User(username, password);
        user_list.put(username, u1);
        return true;
    }

    public boolean login(String username, String password) throws Exception{
        if (!checkFormatInput(username, password)) {
            return false;
        }
        if (!checkUserExist(username)) {
            System.out.println("Not exist user");
            return false;
        }
        User u= user_list.get(username);
        if(!u.getPassword().equals(password)){
            System.out.println("Wrong password!");
            return false;
        }
        return true;
    }
}
