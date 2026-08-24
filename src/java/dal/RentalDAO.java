/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import models.Rental;

/**
 *
 * @author PV
 */
public class RentalDAO extends DBContext {

    PreparedStatement stm;
    ResultSet rs;

    public int InsertRental(int customerID, String startTime, String endTime) {
        int rentalID = 0;
        try {
            String strSQL = "insert into Rental(CustomerID,StartTime,EndTime,Status) values (?,?,?,'PENDING')";
            stm = connection.prepareStatement(strSQL, Statement.RETURN_GENERATED_KEYS);
            stm.setInt(1, customerID);
            stm.setString(2, startTime);
            stm.setString(3, endTime);
            stm.executeUpdate();
            rs = stm.getGeneratedKeys();

            if (rs.next()) {
                rentalID = rs.getInt(1);
            }
        } catch (Exception ex) {
            System.out.println("InsertRental:" + ex.getMessage());
        }
        return rentalID;
    }

    public List<Rental> GetRentals() {
        List<Rental> rentals = new ArrayList<Rental>();
        try {
            String strSQL = "select * from Rental";
            stm = connection.prepareCall(strSQL);
            rs = stm.executeQuery();
            while (rs.next()) {
                int RentalID = rs.getInt("RentalID");
                int CustomerID = rs.getInt("CustomerID");
                String StartTime = rs.getString("StartTime");
                String EndTime = rs.getString("EndTime");
                String Status = rs.getString("Status");
                rentals.add(new Rental(RentalID, CustomerID, StartTime, EndTime, Status));
            }
        } catch (Exception ex) {
            System.out.println("GetRentals:" + ex.getMessage());
        }
        return rentals;
    }

    public List<Rental> GetRentalsByCustomerID(int id) {
        List<Rental> rentals = new ArrayList<Rental>();
        try {
            String strSQL = "select r.RentalID, r.CustomerID, r.StartTime, r.EndTime, r.Status from Customer c join Rental r on c.CustomerID = r.CustomerID where c.CustomerID = ?";
            stm = connection.prepareCall(strSQL);
            stm.setInt(1, id);
            rs = stm.executeQuery();
            while (rs.next()) {
                int RentalID = rs.getInt("RentalID");
                int CustomerID = rs.getInt("CustomerID");
                String StartTime = rs.getString("StartTime");
                String EndTime = rs.getString("EndTime");
                String Status = rs.getString("Status");
                rentals.add(new Rental(RentalID, CustomerID, StartTime, EndTime, Status));
            }
        } catch (Exception ex) {
            System.out.println("GetRentalsByCustomerID:" + ex.getMessage());
        }
        return rentals;
    }

    public void UpdateRental(int id, String updateStatus) {
        try {
            String strSQL = "update Rental set Status = ? where RentalID = ?";
            stm = connection.prepareCall(strSQL);
            stm.setString(1, updateStatus);
            stm.setInt(2, id);
            stm.executeUpdate();
        } catch (Exception ex) {
            System.out.println("UpdateRental:" + ex.getMessage());
        }
    }

    public boolean checkValidDate(String startTime, String endTime) {
        boolean flag = false;
        LocalDate startDate = LocalDate.parse(startTime);
        LocalDate endDate = LocalDate.parse(endTime);
        List<Rental> rentals = GetRentals();
        for (Rental r : rentals) {
            LocalDate start = LocalDate.parse(r.startTime);
            if (startDate.isAfter(endDate) || startDate.isBefore(start)) {
                return flag = true;
            }
        }
        return flag;
    }

}
