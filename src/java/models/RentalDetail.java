/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author PV
 */
public class RentalDetail {
    public int rentalID;
    public int motorbikeID;
    public int totalDay;
    public int pricePerDay;
    public int totalAmount;

    public RentalDetail() {
    }

    public RentalDetail(int rentalID, int motorbikeID, int totalDay, int pricePerDay, int totalAmount) {
        this.rentalID = rentalID;
        this.motorbikeID = motorbikeID;
        this.totalDay = totalDay;
        this.pricePerDay = pricePerDay;
        this.totalAmount = totalAmount;
    }

    public int getRentalID() {
        return rentalID;
    }

    public int getMotorbikeID() {
        return motorbikeID;
    }

    public int getTotalDay() {
        return totalDay;
    }

    public int getPricePerDay() {
        return pricePerDay;
    }

    public int getTotalAmount() {
        return totalAmount;
    }
    
    
}
