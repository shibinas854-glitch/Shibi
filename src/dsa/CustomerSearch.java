package dsa;

import model.Customer;
import java.util.*;

public class CustomerSearch {
    public static Customer linearSearchById(List<Customer> customers,int id){
        for(Customer c:customers) if(c.getCustomerId()==id) return c;
        return null;
    }
    public static List<Customer> searchByName(List<Customer> customers,String name){
        List<Customer> result=new ArrayList<>();
        String q=name.toLowerCase();
        for(Customer c:customers) if(c.getName().toLowerCase().contains(q)) result.add(c);
        return result;
    }
}
