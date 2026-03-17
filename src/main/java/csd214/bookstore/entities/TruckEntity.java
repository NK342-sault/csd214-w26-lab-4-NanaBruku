package csd214.bookstore.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
public class TruckEntity extends ProductEntity {
    @Column(name = "towing_capacity", nullable = false)
    private double towingCapacity;

    public TruckEntity(String ford, String s, int i, int i1, double v) {
    }

    public double getTowingCapacity() {
        return towingCapacity;
    }

    public void setTowingCapacity(double towingCapacity) {
        this.towingCapacity = towingCapacity;
    }

}