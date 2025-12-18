package com.solvd.banking.logic;

public class UserAuth {

    public boolean login(String u, String p){
        return "admin".equals(u) && "1234".equals(p);
    }

    public String getRole(String u){
        return u.equals("admin") ? "SUPER_USER" : "GUEST";
    }
}