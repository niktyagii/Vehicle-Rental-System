package model;

import java.io.Serializable;

public class Customer implements Serializable {

    private static final long serialVersionUID = 1L;

    private String name;
    private String aadhaar;

    public Customer(String name, String aadhaar){
        this.name = name;
        this.aadhaar = aadhaar;
    }

    public String getName(){ return name; }
    public String getAadhaar(){ return aadhaar; }

    @Override
    public String toString(){
        return name + " (" + aadhaar + ")";
    }
}