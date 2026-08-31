package dao;

import model.Service;
import java.sql.*;
import java.time.LocalDate;
import java.util.*;

public class ServiceDAO {
    private Service row(ResultSet r)throws SQLException{
        int m=r.getObject("mechanic_id")==null?0:r.getInt("mechanic_id");
        return new Service(r.getInt("service_id"),r.getInt("customer_id"),r.getInt("vehicle_id"),m,r.getString("service_type"),r.getString("status"),r.getDate("service_date").toLocalDate());
    }
    public boolean insert(Service x){String s="INSERT INTO services(customer_id,vehicle_id,mechanic_id,service_type,status,service_date) VALUES(?,?,?,?,?,?)";try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(s)){p.setInt(1,x.getCustomerId());p.setInt(2,x.getVehicleId());if(x.getMechanicId()>0)p.setInt(3,x.getMechanicId());else p.setNull(3,Types.INTEGER);p.setString(4,x.getServiceType());p.setString(5,x.getStatus());p.setDate(6,Date.valueOf(x.getServiceDate()));p.executeUpdate();return true;}catch(SQLException e){return false;}}
    public boolean update(Service x){String s="UPDATE services SET customer_id=?,vehicle_id=?,mechanic_id=?,service_type=?,status=?,service_date=? WHERE service_id=?";try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(s)){p.setInt(1,x.getCustomerId());p.setInt(2,x.getVehicleId());if(x.getMechanicId()>0)p.setInt(3,x.getMechanicId());else p.setNull(3,Types.INTEGER);p.setString(4,x.getServiceType());p.setString(5,x.getStatus());p.setDate(6,Date.valueOf(x.getServiceDate()));p.setInt(7,x.getServiceId());p.executeUpdate();return true;}catch(SQLException e){return false;}}
    public boolean delete(int id){try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM services WHERE service_id=?")){p.setInt(1,id);p.executeUpdate();return true;}catch(SQLException e){return false;}}
    public List<Service> selectAll(){return select("SELECT * FROM services ORDER BY service_date DESC,service_id DESC",0);}
    public List<Service> selectByCustomer(int id){return select("SELECT * FROM services WHERE customer_id=? ORDER BY service_date DESC,service_id DESC",id);}
    private List<Service> select(String s,int id){List<Service>a=new ArrayList<>();try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(s)){if(s.contains("?"))p.setInt(1,id);try(ResultSet r=p.executeQuery()){while(r.next())a.add(row(r));}}catch(SQLException e){e.printStackTrace();}return a;}
    public boolean updateStatus(int id,String status){try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("UPDATE services SET status=? WHERE service_id=?")){p.setString(1,status);p.setInt(2,id);p.executeUpdate();return true;}catch(SQLException e){return false;}}
    public boolean assignMechanic(int id,int mechanic){try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("UPDATE services SET mechanic_id=?,status='Assigned' WHERE service_id=?")){p.setInt(1,mechanic);p.setInt(2,id);p.executeUpdate();return true;}catch(SQLException e){return false;}}
}
