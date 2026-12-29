/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.group5.hostelmaintenance;

public class LoginValidation {

    public boolean checkLogin(String role, String userId, String password) {

        if (role.equals("Student") &&
            userId.equals("student01") &&
            password.equals("1234")) {
            return true;

        } else if (role.equals("Technician") &&
                   userId.equals("tech01") &&
                   password.equals("1234")) {
            return true;

        } else if (role.equals("Admin") &&
                   userId.equals("admin01") &&
                   password.equals("1234")) {
            return true;

        } else {
            return false;
        }
    }
}