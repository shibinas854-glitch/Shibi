package gui;

import dao.MechanicDAO;
import model.Mechanic;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MechanicManagement extends JFrame {
    private final MechanicDAO dao=new MechanicDAO();private final JTextField id=new JTextField(),name=new JTextField(),phone=new JTextField(),spec=new JTextField();private final JComboBox<String> avail=new JComboBox<>(new String[]{"Available","Busy","On Leave"});private final JTable table=new JTable();
    public MechanicManagement(JFrame parent){
        setTitle("Mechanic Management");setSize(1000,620);UI.center(this);setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        JPanel root=new JPanel(new BorderLayout(10,10));root.setBackground(UI.LIGHT);root.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));JPanel f=UI.card();f.setLayout(new GridLayout(2,4,8,8));
        UI.field(f,"Mechanic ID",id);UI.field(f,"Name",name);UI.field(f,"Phone",phone);UI.field(f,"Specialization",spec);UI.field(f,"Availability",avail);JButton add=UI.button("Add"),up=UI.button("Update"),del=UI.danger("Delete");f.add(add);f.add(up);f.add(del);root.add(f,BorderLayout.NORTH);root.add(new JScrollPane(table),BorderLayout.CENTER);add(root);
        add.addActionListener(e->save(false));up.addActionListener(e->save(true));del.addActionListener(e->delete());table.getSelectionModel().addListSelectionListener(e->fill());load();
    }
    private void load(){List<Mechanic>a=dao.selectAll();table.setModel(new javax.swing.table.DefaultTableModel(a.stream().map(m->new Object[]{m.getMechanicId(),m.getName(),m.getPhone(),m.getSpecialization(),m.getAvailability()}).toArray(Object[][]::new),new Object[]{"ID","Name","Phone","Specialization","Availability"}));}
    private void fill(){int r=table.getSelectedRow();if(r<0)return;r=table.convertRowIndexToModel(r);id.setText(table.getModel().getValueAt(r,0)+"");name.setText(table.getModel().getValueAt(r,1)+"");phone.setText(table.getModel().getValueAt(r,2)+"");spec.setText(table.getModel().getValueAt(r,3)+"");avail.setSelectedItem(table.getModel().getValueAt(r,4));}
    private Mechanic value(){return new Mechanic(id.getText().isBlank()?0:Integer.parseInt(id.getText()),name.getText(),phone.getText(),spec.getText(),avail.getSelectedItem().toString());}
    private void save(boolean u){try{boolean ok=u?dao.update(value()):dao.insert(value());if(ok){UI.info(this,u?"Mechanic updated.":"Mechanic added.");load();}else UI.error(this,"Database operation failed.");}catch(Exception e){UI.error(this,"Enter valid mechanic details.");}}
    private void delete(){try{if(dao.delete(Integer.parseInt(id.getText()))){UI.info(this,"Mechanic deleted.");load();}else UI.error(this,"Delete failed.");}catch(Exception e){UI.error(this,"Select a mechanic first.");}}
}
