package model;

import java.io.Serializable;

public class Rental implements Serializable {
    private int vehicleId;
    private String customerName;

    public Rental(int vehicleId, String customerName) {
        this.vehicleId = vehicleId;
        this.customerName = customerName;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public String getCustomerName() {
        return customerName;
    }
}