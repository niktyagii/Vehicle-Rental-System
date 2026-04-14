package util;

import model.Vehicle;
import model.RentalRecord;
import model.Customer;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileUtil {

    private static final String VEHICLE_FILE = "vehicles.dat";
    private static final String RECORD_FILE = "records.dat";
    private static final String CUSTOMER_FILE = "customers.dat";

    // ================= VEHICLES =================

    public static void saveVehicles(List<Vehicle> vehicles) {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(VEHICLE_FILE))) {

            oos.writeObject(vehicles);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Vehicle> loadVehicles() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(VEHICLE_FILE))) {

            return (List<Vehicle>) ois.readObject();

        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    // ================= RECORDS =================

    public static void saveRecords(List<RentalRecord> records) {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(RECORD_FILE))) {

            oos.writeObject(records);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<RentalRecord> loadRecords() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(RECORD_FILE))) {

            return (List<RentalRecord>) ois.readObject();

        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    // ================= CUSTOMERS =================

    public static void saveCustomers(List<Customer> customers) {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(CUSTOMER_FILE))) {

            oos.writeObject(customers);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Customer> loadCustomers() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(CUSTOMER_FILE))) {

            return (List<Customer>) ois.readObject();

        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}