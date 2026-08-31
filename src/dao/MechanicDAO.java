package dao;

import model.Mechanic;
import java.sql.*;
import java.util.*;

public class MechanicDAO {
    private Mechanic row(ResultSet r)throws SQLException{return new Mechanic(r.getInt(1),r.getString(2),r.getString(3),r.getString(4),r.getString(5));}
    public boolean insert(Mechanic x){String s="INSERT INTO mechanics(name,phone,specialization,availability) VALUES(?,?,?,?)";try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(s)){p.setString(1,x.getName());p.setString(2,x.getPhone());p.setString(3,x.getSpecialization());p.setString(4,x.getAvailability());p.executeUpdate();return true;}catch(SQLException e){return false;}}
    public boolean update(Mechanic x){String s="UPDATE mechanics SET name=?,phone=?,specialization=?,availability=? WHERE mechanic_id=?";try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(s)){p.setString(1,x.getName());p.setString(2,x.getPhone());p.setString(3,x.getSpecialization());p.setString(4,x.getAvailability());p.setInt(5,x.getMechanicId());p.executeUpdate();return true;}catch(SQLException e){return false;}}
    public boolean delete(int id){try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM mechanics WHERE mechanic_id=?")){p.setInt(1,id);p.executeUpdate();return true;}catch(SQLException e){return false;}}
    public List<Mechanic> selectAll(){List<Mechanic>a=new ArrayList<>();try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("SELECT * FROM mechanics ORDER BY mechanic_id DESC");ResultSet r=p.executeQuery()){while(r.next())a.add(row(r));}catch(SQLException e){e.printStackTrace();}return a;}
}
