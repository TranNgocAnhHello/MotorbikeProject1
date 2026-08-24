/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author PV
 */
public class Rental {
    public int rentalID;
    public int customerID;
    public String startTime;
    public String endTime;
    public String status;

    public Rental() {
    }

    public Rental(int rentalID, int customerID, String startTime, String endTime, String status) {
        this.rentalID = rentalID;
        this.customerID = customerID;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
    }

    public int getRentalID() {
        return rentalID;
    }

    public int getCustomerID() {
        return customerID;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public String getStatus() {
        return status;
    }

}
