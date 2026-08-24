/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author PV
 */
public class Motorbike {
    public int motorbikeID;
    public String type;
    public String brand;
    public String description;
    public int modelYear;
    public int pricePerDay;
    public String image;
    public String plateNumber;

    public Motorbike() {
    }

    public Motorbike(int motorbikeID, String type, String brand, String description, int modelYear, int pricePerDay, String image) {
        this(motorbikeID, type, brand, description, modelYear, pricePerDay, image, "");
    }

    public Motorbike(int motorbikeID, String type, String brand, String description, int modelYear, int pricePerDay, String image, String plateNumber) {
        this.motorbikeID = motorbikeID;
        this.type = type;
        this.brand = brand;
        this.description = description;
        this.modelYear = modelYear;
        this.pricePerDay = pricePerDay;
        this.image = image;
        this.plateNumber = plateNumber;
    }

    public int getMotorbikeID() {
        return motorbikeID;
    }

    public String getType() {
        return type;
    }

    public String getBrand() {
        return brand;
    }

    public String getDescription() {
        return description;
    }

    public int getModelYear() {
        return modelYear;
    }

    public int getPricePerDay() {
        return pricePerDay;
    }

    public String getImage() {
        return image;
    }

    public String getPlateNumber() {
        return plateNumber;
    }
}
