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

/**
 *
 * @author PV
 */
public class MotorbikeDAO extends DBContext{
    PreparedStatement stm;
    ResultSet rs;
    
    public List<Motorbike> GetMotorbikes() {
        List<Motorbike> motorbikes = new ArrayList<Motorbike>();
        try{
            String strSQL = "select * from Motorbike";
            stm = connection.prepareCall(strSQL);
            rs = stm.executeQuery();
            while(rs.next()) {
                int MotorbikeID = rs.getInt("MotorbikeID");
                String Type = rs.getString("Type");
                String Brand = rs.getString("Brand");
                String Description = rs.getString("Description");
                int ModelYear = rs.getInt("ModelYear");
                int PricePerDay = rs.getInt("PricePerDay");
                String Image = rs.getString("Image");
                String PlateNumber = rs.getString("PlateNumber");
                motorbikes.add(new Motorbike(MotorbikeID, Type, Brand, Description, ModelYear, PricePerDay, Image, PlateNumber));
            }
        }catch(Exception ex){
            System.out.println("GetMotorbikes:" + ex.getMessage());
        }
        return motorbikes;
    }
    
    public List<Motorbike> SearchMotorbikes(String type, String brand, int modelYear) {
        List<Motorbike> motorbikes = new ArrayList<Motorbike>();
        try {
            StringBuilder sql = new StringBuilder("select * from Motorbike where 1=1");
            if (type != null && !type.isEmpty()) {
                sql.append(" and Type = ?");
            }
            if (brand != null && !brand.isEmpty()) {
                sql.append(" and Brand = ?");
            }
            if (modelYear > 0) {
                sql.append(" and ModelYear = ?");
            }
            stm = connection.prepareStatement(sql.toString());
            int index = 1;
            if (type != null && !type.isEmpty()) {
                stm.setString(index++, type);
            }
            if (brand != null && !brand.isEmpty()) {
                stm.setString(index++, brand);
            }
            if (modelYear > 0) {
                stm.setInt(index++, modelYear);
            }
            rs = stm.executeQuery();
            while (rs.next()) {
                int MotorbikeID = rs.getInt("MotorbikeID");
                String Type = rs.getString("Type");
                String Brand = rs.getString("Brand");
                String Description = rs.getString("Description");
                int ModelYear = rs.getInt("ModelYear");
                int PricePerDay = rs.getInt("PricePerDay");
                String Image = rs.getString("Image");
                String PlateNumber = rs.getString("PlateNumber");
                motorbikes.add(new Motorbike(MotorbikeID, Type, Brand, Description, ModelYear, PricePerDay, Image, PlateNumber));
            }
        } catch (Exception ex) {
            System.out.println("SearchMotorbikes:" + ex.getMessage());
        }
        return motorbikes;
    }
    
    public int GetMotorbikePriceByID(int id) {
        int PricePerDay = 0;
        try{
            String strSQL = "select PricePerDay from Motorbike where MotorbikeID = ?";
            stm = connection.prepareCall(strSQL);
            stm.setInt(1, id);
            rs = stm.executeQuery();
            while(rs.next()) {
                PricePerDay = rs.getInt("PricePerDay");
            }
        }catch(Exception ex){
            System.out.println("GetMotorbikePriceByID:" + ex.getMessage());
        }
        return PricePerDay;
    }
    
    public Motorbike GetMotorbikeByID(int id) {
        try {
            String strSQL = "SELECT * FROM Motorbike WHERE MotorbikeID = ?";
            stm = connection.prepareCall(strSQL);
            stm.setInt(1, id);
            rs = stm.executeQuery();
            if (rs.next()) {
                return new Motorbike(
                        rs.getInt("MotorbikeID"),
                        rs.getString("Type"),
                        rs.getString("Brand"),
                        rs.getString("Description"),
                        rs.getInt("ModelYear"),
                        rs.getInt("PricePerDay"),
                        rs.getString("Image"),
                        rs.getString("PlateNumber")
                );
            }
        } catch (Exception e) {
            System.out.println("GetMotorbikeByID:" + e.getMessage());
        }
        return null;
    }
    
    public void UpdateMotorbike(Motorbike m) {
        try {
            String sql = "UPDATE Motorbike SET Type=?, Brand = ?, Description = ?, ModelYear = ?, PricePerDay = ?, Image = ?, PlateNumber = ? WHERE MotorbikeID = ?";
            stm = connection.prepareStatement(sql);
            stm.setString(1, m.type);
            stm.setString(2, m.brand);
            stm.setString(3, m.description);
            stm.setInt(4, m.modelYear);
            stm.setDouble(5, m.pricePerDay);
            stm.setString(6, m.image);
            stm.setString(7, m.plateNumber);
            stm.setInt(8, m.motorbikeID);
            stm.executeUpdate();
        } catch (Exception e) {
            System.out.println("Update Motorbike:" + e.getMessage());
        }
    }

    public void DeleteMotorbike(int id) {
        try {
            String sql = "DELETE FROM Motorbike WHERE MotorbikeID = ?";
            stm = connection.prepareCall(sql);
            stm.setInt(1, id);
            stm.executeUpdate();
        } catch (Exception e) {
            System.out.println("Update Motorbike:" + e.getMessage());
        }
    }
    public void InsertMotorbike(String type, String brand, String description, int modelYear, int pricePerDay, String image, String plateNumber) {
        try {           
            String sql = "INSERT INTO Motorbike(Type, Brand, Description, ModelYear, PricePerDay, Image, PlateNumber) VALUES (?, ?, ?, ?, ?, ?, ?)";
            stm = connection.prepareStatement(sql);            
            stm.setString(1, type);
            stm.setString(2, brand);
            stm.setString(3, description);
            stm.setInt(4, modelYear);
            stm.setInt(5, pricePerDay);
            stm.setString(6, image);
            stm.setString(7, plateNumber);
            stm.executeUpdate();
        } catch (Exception e) {
            System.out.println("InsertMotorbike: " + e.getMessage());
        }
    }
}
