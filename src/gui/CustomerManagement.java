package gui;

import dao.CustomerDAO;
import dsa.CustomerSearch;
import model.Customer;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class CustomerManagement extends JFrame {
    private final CustomerDAO dao=new CustomerDAO(); private final JTextField id=new JTextField(),name=new JTextField(),phone=new JTextField(),email=new JTextField(),password=new JTextField(),search=new JTextField();
    private final JTable table=new JTable(); private List<Customer> data;
    public CustomerManagement(JFrame parent){
        setTitle("Customer Management");setSize(1000,650);UI.center(this);setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        JPanel root=new JPanel(new BorderLayout(12,12));root.setBackground(UI.LIGHT);root.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        JPanel form=UI.card();form.setLayout(new GridLayout(2,6,8,8));UI.field(form,"ID",id);UI.field(form,"Name",name);UI.field(form,"Phone",phone);UI.field(form,"Email",email);UI.field(form,"Password",password);
        JButton add=UI.button("Add"),upd=UI.button("Update"),del=UI.danger("Delete");form.add(add);form.add(upd);form.add(del);root.add(form,BorderLayout.NORTH);
        JPanel center=new JPanel(new BorderLayout(8,8));center.setOpaque(false);JPanel s=new JPanel(new BorderLayout(5,5));s.setOpaque(false);s.add(new JLabel("Search by ID / Name:"),BorderLayout.WEST);s.add(search,BorderLayout.CENTER);JButton go=UI.button("Search");s.add(go,BorderLayout.EAST);center.add(s,BorderLayout.NORTH);center.add(new JScrollPane(table),BorderLayout.CENTER);root.add(center,BorderLayout.CENTER);add(root);
        add.addActionListener(e->save(false));upd.addActionListener(e->save(true));del.addActionListener(e->delete());go.addActionListener(e->search());table.getSelectionModel().addListSelectionListener(e->fill());load();
    }
    private void load(){data=dao.selectAll();show(data);}
    private void show(List<Customer> a){table.setModel(new javax.swing.table.DefaultTableModel(a.stream().map(x->new Object[]{x.getCustomerId(),x.getName(),x.getPhone(),x.getEmail(),x.getPassword()}).toArray(Object[][]::new),new Object[]{"ID","Name","Phone","Email","Password"}));}
    private void fill(){int r=table.getSelectedRow();if(r<0)return;r=table.convertRowIndexToModel(r);id.setText(table.getModel().getValueAt(r,0).toString());name.setText(table.getModel().getValueAt(r,1).toString());phone.setText(table.getModel().getValueAt(r,2).toString());email.setText(table.getModel().getValueAt(r,3).toString());password.setText(table.getModel().getValueAt(r,4).toString());}
    private Customer value(){return new Customer(id.getText().isBlank()?0:Integer.parseInt(id.getText()),name.getText(),phone.getText(),email.getText(),password.getText());}
    private void save(boolean update){try{boolean ok=update?dao.update(value()):dao.insert(value());if(ok){UI.info(this,update?"Customer updated.":"Customer added.");load();clear();}else UI.error(this,"Database operation failed.");}catch(Exception e){UI.error(this,"Check the entered values.");}}
    private void delete(){try{if(dao.delete(Integer.parseInt(id.getText()))){UI.info(this,"Customer deleted.");load();clear();}else UI.error(this,"Delete failed.");}catch(Exception e){UI.error(this,"Select a customer first.");}}
    private void search(){String q=search.getText().trim();if(q.isBlank()){load();return;}data=dao.selectAll();List<Customer> result;try{result=CustomerSearch.searchByName(data,q);if(result.isEmpty())result=data.stream().filter(c->String.valueOf(c.getCustomerId()).contains(q)).toList();}catch(Exception e){result=List.of();}show(result);}
    private void clear(){id.setText("");name.setText("");phone.setText("");email.setText("");password.setText("");}
}
