package model;

import java.time.LocalDate;

public class Service {
    private int serviceId, customerId, vehicleId, mechanicId;
    private String serviceType, status;
    private LocalDate serviceDate;

    public Service() {}
    public Service(int id,int customerId,int vehicleId,int mechanicId,String type,String status,LocalDate date){
        this.serviceId=id;this.customerId=customerId;this.vehicleId=vehicleId;this.mechanicId=mechanicId;
        this.serviceType=type;this.status=status;this.serviceDate=date;
    }
    public int getServiceId(){return serviceId;} public void setServiceId(int v){serviceId=v;}
    public int getCustomerId(){return customerId;} public void setCustomerId(int v){customerId=v;}
    public int getVehicleId(){return vehicleId;} public void setVehicleId(int v){vehicleId=v;}
    public int getMechanicId(){return mechanicId;} public void setMechanicId(int v){mechanicId=v;}
    public String getServiceType(){return serviceType;} public void setServiceType(String v){serviceType=v;}
    public String getStatus(){return status;} public void setStatus(String v){status=v;}
    public LocalDate getServiceDate(){return serviceDate;} public void setServiceDate(LocalDate v){serviceDate=v;}
}
