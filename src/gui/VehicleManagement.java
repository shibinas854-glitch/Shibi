package gui;

import dao.VehicleDAO;
import model.Vehicle;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class VehicleManagement extends JFrame {
    private final VehicleDAO dao=new VehicleDAO();private final JTextField id=new JTextField(),cid=new JTextField(),num=new JTextField(),brand=new JTextField(),model=new JTextField(),year=new JTextField();private final JTable table=new JTable();
    public VehicleManagement(JFrame parent){
        setTitle("Vehicle Management");setSize(1000,650);UI.center(this);setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        JPanel root=new JPanel(new BorderLayout(10,10));root.setBackground(UI.LIGHT);root.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        JPanel f=UI.card();f.setLayout(new GridLayout(2,5,8,8));UI.field(f,"Vehicle ID",id);UI.field(f,"Customer ID",cid);UI.field(f,"Vehicle Number",num);UI.field(f,"Brand",brand);UI.field(f,"Model",model);UI.field(f,"Year",year);
        JButton add=UI.button("Add"),up=UI.button("Update"),del=UI.danger("Delete");f.add(add);f.add(up);f.add(del);root.add(f,BorderLayout.NORTH);root.add(new JScrollPane(table),BorderLayout.CENTER);add(root);
        add.addActionListener(e->save(false));up.addActionListener(e->save(true));del.addActionListener(e->delete());table.getSelectionModel().addListSelectionListener(e->fill());load();
    }
    private void load(){List<Vehicle>a=dao.selectAll();table.setModel(new javax.swing.table.DefaultTableModel(a.stream().map(v->new Object[]{v.getVehicleId(),v.getCustomerId(),v.getVehicleNumber(),v.getBrand(),v.getModel(),v.getYear()}).toArray(Object[][]::new),new Object[]{"ID","Customer","Number","Brand","Model","Year"}));}
    private void fill(){int r=table.getSelectedRow();if(r<0)return;r=table.convertRowIndexToModel(r);id.setText(table.getModel().getValueAt(r,0)+"");cid.setText(table.getModel().getValueAt(r,1)+"");num.setText(table.getModel().getValueAt(r,2)+"");brand.setText(table.getModel().getValueAt(r,3)+"");model.setText(table.getModel().getValueAt(r,4)+"");year.setText(table.getModel().getValueAt(r,5)+"");}
    private Vehicle value(){return new Vehicle(id.getText().isBlank()?0:Integer.parseInt(id.getText()),Integer.parseInt(cid.getText()),num.getText(),brand.getText(),model.getText(),Integer.parseInt(year.getText()));}
    private void save(boolean u){try{boolean ok=u?dao.update(value()):dao.insert(value());if(ok){UI.info(this,u?"Vehicle updated.":"Vehicle added.");load();}else UI.error(this,"Database operation failed. Check Customer ID and unique vehicle number.");}catch(Exception e){UI.error(this,"Enter valid vehicle details.");}}
    private void delete(){try{if(dao.delete(Integer.parseInt(id.getText()))){UI.info(this,"Vehicle deleted.");load();}else UI.error(this,"Delete failed.");}catch(Exception e){UI.error(this,"Select a vehicle first.");}}
}
