package model;

public class Customer {
    private int customerId;
    private String name, phone, email, password;

    public Customer() {}
    public Customer(int id, String name, String phone, String email, String password) {
        this.customerId=id; this.name=name; this.phone=phone; this.email=email; this.password=password;
    }
    public int getCustomerId(){return customerId;} public void setCustomerId(int v){customerId=v;}
    public String getName(){return name;} public void setName(String v){name=v;}
    public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getPassword(){return password;} public void setPassword(String v){password=v;}
}
