/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import models.Account;

public class AccountDAO extends DBContext {
    PreparedStatement stm;
    ResultSet rs;
    
    public Account GetAccountById(String id) {
        Account account = null;
        try {
            String strSQL = "select * from Account where Username = ?";
            stm = connection.prepareStatement(strSQL);
            stm.setString(1, id);
            rs = stm.executeQuery();
            while (rs.next()) {
                int AccountID = rs.getInt("AccountID");
                String Username = rs.getString("Username");
                String Password = rs.getString("Password");
                int RoleID = rs.getInt("RoleID");
                account = new Account(AccountID, Username, Password, RoleID);
            }
        } catch (Exception ex) {
            System.out.println("GetAccountById:" + ex.getMessage());
        }
        return account;
    }
}

