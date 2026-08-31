package gui;

import dao.*;
import model.*;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class ServiceBooking extends JFrame {
    private final ServiceDAO sdao=new ServiceDAO();private final VehicleDAO vdao=new VehicleDAO();private final MechanicDAO mdao=new MechanicDAO();
    private final JComboBox<String> vehicle=new JComboBox<>(),type=new JComboBox<>(new String[]{"General Service","Oil Change","Brake Service","AC Service","Engine Repair","Wheel Alignment"});
    private final JTextField customer=new JTextField(),date=new JTextField(LocalDate.now().toString());private final JTable table=new JTable();private final boolean admin;private final int customerId;
    public ServiceBooking(JFrame parent,boolean admin,int customerId){
        this.admin=admin;this.customerId=customerId;setTitle(admin?"Service Management":"Book Service");setSize(1100,680);UI.center(this);setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        JPanel root=new JPanel(new BorderLayout(10,10));root.setBackground(UI.LIGHT);root.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        JPanel f=UI.card();f.setLayout(new GridLayout(2,4,8,8));customer.setText(String.valueOf(customerId));customer.setEnabled(admin);
        UI.field(f,"Customer ID",customer);UI.field(f,"Vehicle",vehicle);UI.field(f,"Service Type",type);UI.field(f,"Date (YYYY-MM-DD)",date);
        JButton save=UI.button(admin?"Add Service":"Book Service");f.add(save);
        if(admin){JButton del=UI.danger("Delete Selected");f.add(del);del.addActionListener(e->delete());}
        root.add(f,BorderLayout.NORTH);root.add(new JScrollPane(table),BorderLayout.CENTER);add(root);
        customer.addActionListener(e->loadVehicles());save.addActionListener(e->save());table.getSelectionModel().addListSelectionListener(e->fill());
        if(customerId>0)loadVehicles();load();
    }
    private void loadVehicles(){try{vehicle.removeAllItems();for(Vehicle v:vdao.selectByCustomer(Integer.parseInt(customer.getText().trim())))vehicle.addItem(v.getVehicleId()+" - "+v.getVehicleNumber()+" - "+v.getBrand()+" "+v.getModel());}catch(Exception ignored){}}
    private void load(){List<Service>a=admin?sdao.selectAll():sdao.selectByCustomer(customerId);table.setModel(new javax.swing.table.DefaultTableModel(a.stream().map(x->new Object[]{x.getServiceId(),x.getCustomerId(),x.getVehicleId(),x.getMechanicId()==0?"-":x.getMechanicId(),x.getServiceType(),x.getStatus(),x.getServiceDate()}).toArray(Object[][]::new),new Object[]{"ID","Customer","Vehicle","Mechanic","Type","Status","Date"}));}
    private void save(){try{String v=vehicle.getSelectedItem().toString();int vid=Integer.parseInt(v.split(" - ")[0]);Service x=new Service(0,Integer.parseInt(customer.getText()),vid,0,type.getSelectedItem().toString(),"Pending",LocalDate.parse(date.getText()));if(sdao.insert(x)){UI.info(this,"Service request created.");load();}else UI.error(this,"Could not create service.");}catch(Exception e){UI.error(this,"Enter valid customer, vehicle and date.");}}
    private void fill(){}
    private void delete(){int r=table.getSelectedRow();if(r<0){UI.error(this,"Select a service.");return;}int id=(int)table.getValueAt(r,0);if(sdao.delete(id)){UI.info(this,"Service deleted.");load();}}
}
