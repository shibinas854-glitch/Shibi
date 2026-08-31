package model;

public class Mechanic {
    private int mechanicId;
    private String name, phone, specialization, availability;

    public Mechanic() {}
    public Mechanic(int id,String name,String phone,String specialization,String availability){
        this.mechanicId=id;this.name=name;this.phone=phone;this.specialization=specialization;this.availability=availability;
    }
    public int getMechanicId(){return mechanicId;} public void setMechanicId(int v){mechanicId=v;}
    public String getName(){return name;} public void setName(String v){name=v;}
    public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
    public String getSpecialization(){return specialization;} public void setSpecialization(String v){specialization=v;}
    public String getAvailability(){return availability;} public void setAvailability(String v){availability=v;}
}
