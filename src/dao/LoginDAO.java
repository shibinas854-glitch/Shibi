package dao;

import java.sql.*;

public class LoginDAO {
    public int authenticateAdmin(String username,String password) {
        String sql="SELECT admin_id FROM admin WHERE username=? AND password=?";
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(sql)){
            p.setString(1,username);p.setString(2,password);
            try(ResultSet r=p.executeQuery()){return r.next()?r.getInt(1):-1;}
        }catch(SQLException e){e.printStackTrace();return -1;}
    }
    public int authenticateCustomer(String email,String password) {
        String sql="SELECT customer_id FROM customers WHERE email=? AND password=?";
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(sql)){
            p.setString(1,email);p.setString(2,password);
            try(ResultSet r=p.executeQuery()){return r.next()?r.getInt(1):-1;}
        }catch(SQLException e){e.printStackTrace();return -1;}
    }
}
