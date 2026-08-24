/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package viewmodels;

import models.Motorbike;

/**
 *
 * @author PV
 */
public class RentalDetailMore {
    public int rentalID;
    public int totalDay;
    public int pricePerDay;
    public int totalAmount;
    public Motorbike motorbike;

    public RentalDetailMore() {
    }

    public RentalDetailMore(int rentalID, int totalDay, int pricePerDay, int totalAmount, Motorbike motorbike) {
        this.rentalID = rentalID;
        this.totalDay = totalDay;
        this.pricePerDay = pricePerDay;
        this.totalAmount = totalAmount;
        this.motorbike = motorbike;
    }

    public int getRentalID() {
        return rentalID;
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

    public Motorbike getMotorbike() {
        return motorbike;
    }
    
    
    
}
