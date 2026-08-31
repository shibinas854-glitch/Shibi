package dao;

import model.Customer;
import java.sql.*;
import java.util.*;

public class CustomerDAO {
    public boolean insert(Customer x){
        String s="INSERT INTO customers(name,phone,email,password) VALUES(?,?,?,?)";
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(s)){p.setString(1,x.getName());p.setString(2,x.getPhone());p.setString(3,x.getEmail());p.setString(4,x.getPassword());p.executeUpdate();return true;}catch(SQLException e){return false;}
    }
    public boolean update(Customer x){
        String s="UPDATE customers SET name=?,phone=?,email=?,password=? WHERE customer_id=?";
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(s)){p.setString(1,x.getName());p.setString(2,x.getPhone());p.setString(3,x.getEmail());p.setString(4,x.getPassword());p.setInt(5,x.getCustomerId());p.executeUpdate();return true;}catch(SQLException e){return false;}
    }
    public boolean delete(int id){
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM customers WHERE customer_id=?")){p.setInt(1,id);p.executeUpdate();return true;}catch(SQLException e){return false;}
    }
    public List<Customer> selectAll(){
        List<Customer> list=new ArrayList<>(); String s="SELECT * FROM customers ORDER BY customer_id DESC";
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(s);ResultSet r=p.executeQuery()){
            while(r.next())list.add(new Customer(r.getInt("customer_id"),r.getString("name"),r.getString("phone"),r.getString("email"),r.getString("password")));
        }catch(SQLException e){e.printStackTrace();} return list;
    }
    public Customer selectById(int id){
        String s="SELECT * FROM customers WHERE customer_id=?";
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(s)){p.setInt(1,id);try(ResultSet r=p.executeQuery()){if(r.next())return new Customer(r.getInt(1),r.getString(2),r.getString(3),r.getString(4),r.getString(5));}}catch(SQLException e){} return null;
    }
    public List<Customer> search(String q){
        List<Customer> out=new ArrayList<>(); String s="SELECT * FROM customers WHERE CAST(customer_id AS CHAR) LIKE ? OR name LIKE ? ORDER BY name";
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(s)){String x="%"+q+"%";p.setString(1,x);p.setString(2,x);try(ResultSet r=p.executeQuery()){while(r.next())out.add(new Customer(r.getInt(1),r.getString(2),r.getString(3),r.getString(4),r.getString(5)));}}catch(SQLException e){e.printStackTrace();}return out;
    }
}
