package dao;

import model.Bill;
import java.math.BigDecimal;
import java.sql.*;
import java.util.*;

public class BillDAO {
    private Bill row(ResultSet r)throws SQLException{return new Bill(r.getInt(1),r.getInt(2),r.getInt(3),r.getBigDecimal(4),r.getString(5),r.getDate(6).toLocalDate());}
    public boolean insert(Bill x){String s="INSERT INTO bills(service_id,customer_id,amount,payment_status,bill_date) VALUES(?,?,?,?,?)";try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(s)){p.setInt(1,x.getServiceId());p.setInt(2,x.getCustomerId());p.setBigDecimal(3,x.getAmount());p.setString(4,x.getPaymentStatus());p.setDate(5,Date.valueOf(x.getBillDate()));p.executeUpdate();return true;}catch(SQLException e){return false;}}
    public boolean update(Bill x){String s="UPDATE bills SET service_id=?,customer_id=?,amount=?,payment_status=?,bill_date=? WHERE bill_id=?";try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(s)){p.setInt(1,x.getServiceId());p.setInt(2,x.getCustomerId());p.setBigDecimal(3,x.getAmount());p.setString(4,x.getPaymentStatus());p.setDate(5,Date.valueOf(x.getBillDate()));p.setInt(6,x.getBillId());p.executeUpdate();return true;}catch(SQLException e){return false;}}
    public boolean delete(int id){try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM bills WHERE bill_id=?")){p.setInt(1,id);p.executeUpdate();return true;}catch(SQLException e){return false;}}
    public List<Bill> selectAll(){return select("SELECT * FROM bills ORDER BY bill_date DESC,bill_id DESC",0);}
    public List<Bill> selectByCustomer(int id){return select("SELECT * FROM bills WHERE customer_id=? ORDER BY bill_date DESC,bill_id DESC",id);}
    private List<Bill> select(String s,int id){List<Bill>a=new ArrayList<>();try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(s)){if(s.contains("?"))p.setInt(1,id);try(ResultSet r=p.executeQuery()){while(r.next())a.add(row(r));}}catch(SQLException e){e.printStackTrace();}return a;}
}
