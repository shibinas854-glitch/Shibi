package model;

public class Vehicle {
    private int vehicleId, customerId, year;
    private String vehicleNumber, brand, model;

    public Vehicle() {}
    public Vehicle(int id,int customerId,String number,String brand,String model,int year){
        this.vehicleId=id;this.customerId=customerId;this.vehicleNumber=number;this.brand=brand;this.model=model;this.year=year;
    }
    public int getVehicleId(){return vehicleId;} public void setVehicleId(int v){vehicleId=v;}
    public int getCustomerId(){return customerId;} public void setCustomerId(int v){customerId=v;}
    public String getVehicleNumber(){return vehicleNumber;} public void setVehicleNumber(String v){vehicleNumber=v;}
    public String getBrand(){return brand;} public void setBrand(String v){brand=v;}
    public String getModel(){return model;} public void setModel(String v){model=v;}
    public int getYear(){return year;} public void setYear(int v){year=v;}
}
