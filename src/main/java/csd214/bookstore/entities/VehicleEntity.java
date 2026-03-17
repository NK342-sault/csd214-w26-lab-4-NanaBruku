package csd214.bookstore.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;



@Entity
public class VehicleEntity extends ProductEntity {
    @Column(name = "make")
    private String make;

    @Column(name = "model")
    private String model;

    @Column(name = "year", nullable = false)
    private int year;


    @Column(name = "mileage", nullable = false)
    private int mileage;

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    public VehicleEntity(String make) {
        this.make = make;
    }
}