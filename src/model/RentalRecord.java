package model;

public class RentalRecord {

    private String name;
    private String aadhaar;
    private String vehicle;
    private int days;
    private double total;

    public RentalRecord(String name, String aadhaar, String vehicle, int days, double total){
        this.name = name;
        this.aadhaar = aadhaar;
        this.vehicle = vehicle;
        this.days = days;
        this.total = total;
    }

    public String getName(){ return name; }
    public String getAadhaar(){ return aadhaar; }
    public String getVehicle(){ return vehicle; }
    public int getDays(){ return days; }
    public double getTotal(){ return total; }
}