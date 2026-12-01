package ltweb.email.data;

import ltweb.email.model.User;

import java.io.*;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class UserIO {
    public static boolean add(User user, String filepath) {
        try {
            File file = new File(filepath);
            PrintWriter out = new PrintWriter(new FileWriter(file, true));
            out.println(user.getEmail() + "|"
                    + user.getFirstName() + "|"
                    + user.getLastName());
            out.close();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static ArrayList<User> getUsers(String filepath) {
        ArrayList<User> users = new ArrayList<>();
        try {
            File file = new File(filepath);
            if (!file.exists()) {
                return users;
            }
            BufferedReader in = new BufferedReader(new FileReader(file));
            String line = in.readLine();
            while (line != null) {
                if (!line.trim().isEmpty()) {
                    StringTokenizer t = new StringTokenizer(line, "|");
                    if (t.countTokens() >= 3) {
                        String email = t.nextToken();
                        String firstName = t.nextToken();
                        String lastName = t.nextToken();
                        User user = new User(firstName, lastName, email, "", "");
                        users.add(user);
                    }
                }
                line = in.readLine();
            }
            in.close();
            return users;
        } catch (IOException e) {
            e.printStackTrace();
            return users;
        }
    }
}
