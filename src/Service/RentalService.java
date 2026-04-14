package Service;

import model.Vehicle;
import model.Customer;
import model.RentalRecord;
import util.FileUtil;

import java.util.*;

public class RentalService {

    private List<Vehicle> vehicles;
    private List<RentalRecord> records;
    private List<Customer> customers;

    private int nextId = 1;

    public RentalService(){

        vehicles = FileUtil.loadVehicles();
        records = FileUtil.loadRecords();
        customers = FileUtil.loadCustomers();

        if(vehicles == null) vehicles = new ArrayList<>();
        if(records == null) records = new ArrayList<>();
        if(customers == null) customers = new ArrayList<>();

        // generate next id
        for(Vehicle v : vehicles){
            if(v.getId() >= nextId){
                nextId = v.getId() + 1;
            }
        }
    }

    // ================= VEHICLE =================

    public void addVehicle(Vehicle v){
        v.setId(nextId++);
        v.setAvailable(true);
        vehicles.add(v);
        FileUtil.saveVehicles(vehicles);
    }

    public List<Vehicle> getAllVehicles(){
        return vehicles;
    }

    public List<Vehicle> getAvailableVehicles(){
        List<Vehicle> list = new ArrayList<>();
        for(Vehicle v : vehicles){
            if(v.isAvailable()) list.add(v);
        }
        return list;
    }

    // ================= RENT =================

    public boolean rentVehicle(int id, Customer c, int days){

        for(Vehicle v : vehicles){

            if(v.getId() == id && v.isAvailable()){

                v.setAvailable(false);

                double total = v.getPrice() * days;

                // Save record
                records.add(new RentalRecord(
                        c.getName(),
                        c.getAadhaar(),
                        v.getName(),
                        days,
                        total
                ));

                // Save customer (avoid duplicates)
                boolean exists = false;
                for(Customer cust : customers){
                    if(cust.getAadhaar().equals(c.getAadhaar())){
                        exists = true;
                        break;
                    }
                }

                if(!exists){
                    customers.add(c);
                }

                // SAVE ALL
                FileUtil.saveVehicles(vehicles);
                FileUtil.saveRecords(records);
                FileUtil.saveCustomers(customers);

                return true;
            }
        }

        return false;
    }

    // ================= RETURN =================

    public boolean returnVehicle(int id){
        for(Vehicle v : vehicles){
            if(v.getId() == id && !v.isAvailable()){
                v.setAvailable(true);
                FileUtil.saveVehicles(vehicles);
                return true;
            }
        }
        return false;
    }

    // ================= GETTERS =================

    public List<RentalRecord> getRecords(){
        return records;
    }

    public List<Customer> getCustomers(){
        return customers;
    }

    public int getTotalVehicles(){ return vehicles.size(); }

    public int getAvailableCount(){
        int c=0;
        for(Vehicle v:vehicles) if(v.isAvailable()) c++;
        return c;
    }

    public int getRentedCount(){
        int c=0;
        for(Vehicle v:vehicles) if(!v.isAvailable()) c++;
        return c;
    }

    public double getTotalRevenue(){
        double t=0;
        for(RentalRecord r:records) t+=r.getTotal();
        return t;
    }
}