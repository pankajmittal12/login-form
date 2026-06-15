package com.example.loginforms;

import java.util.ArrayList;

public class DataHolder {
    public static ArrayList<String> email = new ArrayList<>();
    public static ArrayList<String> password = new ArrayList<>();
    public DataHolder(String string, String string2) {
        email.add(string);

        password.add(string2);
    }
}