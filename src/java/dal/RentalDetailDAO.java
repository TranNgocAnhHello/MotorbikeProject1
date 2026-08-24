/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import models.Motorbike;
import viewmodels.RentalDetailMore;

/**
 *
 * @author PV
 */
public class RentalDetailDAO extends DBContext {

    PreparedStatement stm;
    ResultSet rs;

    public void InsertRentalDetail(int rentalID, int motorbikeID, int totalDay, int pricePerDay, int totalAmount) {
        try {
            String strSQL = "INSERT INTO RentalDetail VALUES (?,?,?,?,?)";
            stm = connection.prepareCall(strSQL);
            stm.setInt(1, rentalID);
            stm.setInt(2, motorbikeID);
            stm.setInt(3, totalDay);
            stm.setInt(4, pricePerDay);
            stm.setInt(5, totalAmount);
            stm.executeUpdate();
        } catch (Exception ex) {
            System.out.println("InsertRentalDetail:" + ex.getMessage());
        }
    }

    public List<RentalDetailMore> GetRentalDetailListByRentalID(int id) {
        List<RentalDetailMore> rentalDetails = new ArrayList<>();
        try {
            String strSQL = "select m.MotorbikeID, Type, Brand, Description, ModelYear, m.PricePerDay, Image, rd.RentalID, rd.TotalDay, rd.PricePerDay, rd.TotalAmount from Motorbike m join RentalDetail rd on m.MotorbikeID = rd.MotorbikeID where rd.RentalID = ?";
            stm = connection.prepareCall(strSQL);
            stm.setInt(1, id);
            rs = stm.executeQuery();
            while (rs.next()) {
                int RentalID = rs.getInt("RentalID");
                int MotorbikeID = rs.getInt("MotorbikeID");
                int TotalDay = rs.getInt("TotalDay");
                int PricePerDayrd = rs.getInt("PricePerDay");
                int TotalAmount = rs.getInt("TotalAmount");
                String Type = rs.getString("Type");
                String Brand = rs.getString("Brand");
                String Description = rs.getString("Description");
                int ModelYear = rs.getInt("ModelYear");
                int PricePerDaym = rs.getInt("PricePerDay");
                String Image = rs.getString("Image");
                Motorbike motorbike = new Motorbike(MotorbikeID, Type, Brand, Description, ModelYear, PricePerDaym,
                        Image);
                rentalDetails.add(new RentalDetailMore(RentalID, TotalDay, PricePerDayrd, TotalAmount, motorbike));
            }
        } catch (Exception ex) {
            System.out.println("GetRentalDetailListByRentalID:" + ex.getMessage());
        }
        return rentalDetails;
    }
}
