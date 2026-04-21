package service;

import java.util.HashMap;
import java.util.Map;

public class AuthService {

    private static Map<String, String> users = new HashMap<>();

    public static boolean register(String user, String pass) {
        if (users.containsKey(user)) return false;
        users.put(user, pass);
        return true;
    }

    public static boolean login(String user, String pass) {
        return users.containsKey(user) && users.get(user).equals(pass);
    }
}

