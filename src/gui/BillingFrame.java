package gui;

import dao.*;
import dsa.BillSorter;
import model.*;
import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class BillingFrame extends JFrame {
    private final BillDAO bdao=new BillDAO();private final ServiceDAO sdao=new ServiceDAO();private final JTextField billId=new JTextField(),serviceId=new JTextField(),customerId=new JTextField(),amount=new JTextField(),date=new JTextField(LocalDate.now().toString());private final JComboBox<String> payment=new JComboBox<>(new String[]{"Unpaid","Paid","Partially Paid"});private final JTable table=new JTable();private final boolean admin;private final int cid;
    public BillingFrame(JFrame parent,boolean admin,int customerId){
        this.admin=admin;this.cid=customerId;setTitle("Billing");setSize(1100,680);UI.center(this);setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        JPanel root=new JPanel(new BorderLayout(10,10));root.setBackground(UI.LIGHT);root.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        JPanel f=UI.card();f.setLayout(new GridLayout(2,6,8,8));billId.setEnabled(false);customerId.setText(String.valueOf(customerId));customerId.setEnabled(admin);
        UI.field(f,"Bill ID",billId);UI.field(f,"Service ID",serviceId);UI.field(f,"Customer ID",customerId);UI.field(f,"Amount",amount);UI.field(f,"Payment Status",payment);UI.field(f,"Bill Date",date);
        JButton save=UI.button("Generate / Update");f.add(save);JButton del=UI.danger("Delete");f.add(del);JButton sort=UI.button("Sort Amount ↓");f.add(sort);root.add(f,BorderLayout.NORTH);root.add(new JScrollPane(table),BorderLayout.CENTER);add(root);
        save.addActionListener(e->save());del.addActionListener(e->delete());sort.addActionListener(e->sort());table.getSelectionModel().addListSelectionListener(e->fill());load();
    }
    private void load(){List<Bill>a=admin?bdao.selectAll():bdao.selectByCustomer(cid);show(a);}
    private void show(List<Bill>a){table.setModel(new javax.swing.table.DefaultTableModel(a.stream().map(b->new Object[]{b.getBillId(),b.getServiceId(),b.getCustomerId(),b.getAmount(),b.getPaymentStatus(),b.getBillDate()}).toArray(Object[][]::new),new Object[]{"Bill","Service","Customer","Amount","Payment","Date"}));}
    private void fill(){int r=table.getSelectedRow();if(r<0)return;r=table.convertRowIndexToModel(r);billId.setText(table.getModel().getValueAt(r,0)+"");serviceId.setText(table.getModel().getValueAt(r,1)+"");customerId.setText(table.getModel().getValueAt(r,2)+"");amount.setText(table.getModel().getValueAt(r,3)+"");payment.setSelectedItem(table.getModel().getValueAt(r,4));date.setText(table.getModel().getValueAt(r,5)+"");}
    private void save(){try{int sid=Integer.parseInt(serviceId.getText()),c=Integer.parseInt(customerId.getText());BigDecimal a=new BigDecimal(amount.getText());Bill b=new Bill(billId.getText().isBlank()?0:Integer.parseInt(billId.getText()),sid,c,a,payment.getSelectedItem().toString(),LocalDate.parse(date.getText()));boolean ok=b.getBillId()==0?bdao.insert(b):bdao.update(b);if(ok){UI.info(this,b.getBillId()==0?"Bill generated.":"Bill updated.");load();}else UI.error(this,"Billing operation failed.");}catch(Exception e){UI.error(this,"Enter valid bill details.");}}
    private void delete(){try{if(bdao.delete(Integer.parseInt(billId.getText()))){UI.info(this,"Bill deleted.");load();}}catch(Exception e){UI.error(this,"Select a bill first.");}}
    private void sort(){List<Bill>a=admin?bdao.selectAll():bdao.selectByCustomer(cid);BillSorter.sortByAmount(a,false);show(a);}
}
