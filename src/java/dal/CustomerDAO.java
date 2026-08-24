/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author PV
 */
public class CustomerDAO extends DBContext {
    PreparedStatement stm;
    ResultSet rs;

    public int GetCustomerIDByAccountID(int accountID) {
        int CustomerID = -1;
        try {
            String strSQL = "select * from Customer where AccountID = ?";
            stm = connection.prepareCall(strSQL);
            stm.setInt(1, accountID);
            rs = stm.executeQuery();
            while (rs.next()) {
                CustomerID = rs.getInt("CustomerID");
            }
        } catch (Exception ex) {
            System.out.println("GetCustomerIDByAccountID:" + ex.getMessage());
        }
        return CustomerID;
    }
}
