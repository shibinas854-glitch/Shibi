package dao;

import model.Vehicle;
import java.sql.*;
import java.util.*;

public class VehicleDAO {
    private Vehicle row(ResultSet r)throws SQLException{return new Vehicle(r.getInt(1),r.getInt(2),r.getString(3),r.getString(4),r.getString(5),r.getInt(6));}
    public boolean insert(Vehicle x){String s="INSERT INTO vehicles(customer_id,vehicle_number,brand,model,year) VALUES(?,?,?,?,?)";try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(s)){p.setInt(1,x.getCustomerId());p.setString(2,x.getVehicleNumber());p.setString(3,x.getBrand());p.setString(4,x.getModel());p.setInt(5,x.getYear());p.executeUpdate();return true;}catch(SQLException e){return false;}}
    public boolean update(Vehicle x){String s="UPDATE vehicles SET customer_id=?,vehicle_number=?,brand=?,model=?,year=? WHERE vehicle_id=?";try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(s)){p.setInt(1,x.getCustomerId());p.setString(2,x.getVehicleNumber());p.setString(3,x.getBrand());p.setString(4,x.getModel());p.setInt(5,x.getYear());p.setInt(6,x.getVehicleId());p.executeUpdate();return true;}catch(SQLException e){return false;}}
    public boolean delete(int id){try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM vehicles WHERE vehicle_id=?")){p.setInt(1,id);p.executeUpdate();return true;}catch(SQLException e){return false;}}
    public List<Vehicle> selectAll(){return select("SELECT * FROM vehicles ORDER BY vehicle_id DESC",0);}
    public List<Vehicle> selectByCustomer(int customerId){return select("SELECT * FROM vehicles WHERE customer_id=? ORDER BY vehicle_id DESC",customerId);}
    private List<Vehicle> select(String s,int id){List<Vehicle> a=new ArrayList<>();try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(s)){if(s.contains("?"))p.setInt(1,id);try(ResultSet r=p.executeQuery()){while(r.next())a.add(row(r));}}catch(SQLException e){e.printStackTrace();}return a;}
}
