/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author PV
 */
public class Account {
    public int accountID;
    public String username;
    public String password;
    public int roleID;

    public Account() {
    }

    public Account(int accountID, String username, String password, int roleID) {
        this.accountID = accountID;
        this.username = username;
        this.password = password;
        this.roleID = roleID;
    }

    public int getAccountID() {
        return accountID;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public int getRoleID() {
        return roleID;
    }  
}
