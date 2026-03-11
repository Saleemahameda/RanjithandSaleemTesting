package ArrayandHashSetandHashMap;

import java.util.HashMap;

public class HashMap_KeyValuePairs {
    public static void main(String[] args) {

        HashMap<String, String> loginData = new HashMap<>();

        // Put key-value pairs
        loginData.put("username1", "pass123");
        loginData.put("username2", "hello456");
        loginData.put("admin", "admin@123");

        System.out.println("Map: " + loginData);

        // Get value by key
        System.out.println("Password for admin: " + loginData.get("admin"));

        // Loop through all keys
        System.out.println("\nAll usernames and passwords:");
        for (String key : loginData.keySet()) {
            System.out.println(key + " → " + loginData.get(key));
        }
    }
}