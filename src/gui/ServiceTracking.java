package gui;

import dao.*;
import dsa.ServiceQueue;
import model.*;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ServiceTracking extends JFrame {
    private final ServiceDAO dao=new ServiceDAO();private final MechanicDAO mdao=new MechanicDAO();private final JComboBox<String> status=new JComboBox<>(new String[]{"Pending","Assigned","In Progress","Completed"});private final JComboBox<String> mechanic=new JComboBox<>();private final JTable table=new JTable();private final boolean admin;private final int customerId;
    public ServiceTracking(JFrame parent,boolean admin,int customerId){
        this.admin=admin;this.customerId=customerId;setTitle("Service Tracking");setSize(1100,650);UI.center(this);setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        JPanel root=new JPanel(new BorderLayout(10,10));root.setBackground(UI.LIGHT);root.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        JPanel actions=UI.card();actions.setLayout(new FlowLayout(FlowLayout.LEFT,10,10));actions.add(new JLabel("Status:"));actions.add(status);if(admin){actions.add(new JLabel("Mechanic:"));actions.add(mechanic);}
        JButton update=UI.button(admin?"Update Service":"Refresh");actions.add(update);root.add(actions,BorderLayout.NORTH);root.add(new JScrollPane(table),BorderLayout.CENTER);add(root);
        update.addActionListener(e->{if(admin)update();else load();});load();if(admin)loadMechanics();
    }
    private void load(){List<Service>a=admin?dao.selectAll():dao.selectByCustomer(customerId);ServiceQueue q=new ServiceQueue();a.stream().filter(x->x.getStatus().equals("Pending")).forEach(q::enqueue);
        table.setModel(new javax.swing.table.DefaultTableModel(a.stream().map(x->new Object[]{x.getServiceId(),x.getCustomerId(),x.getVehicleId(),x.getMechanicId()==0?"-":x.getMechanicId(),x.getServiceType(),x.getStatus(),x.getServiceDate()}).toArray(Object[][]::new),new Object[]{"ID","Customer","Vehicle","Mechanic","Type","Status","Date"}));
    }
    private void loadMechanics(){mechanic.removeAllItems();for(Mechanic m:mdao.selectAll())mechanic.addItem(m.getMechanicId()+" - "+m.getName());}
    private void update(){int r=table.getSelectedRow();if(r<0){UI.error(this,"Select a service.");return;}int id=(int)table.getValueAt(r,0);try{String st=status.getSelectedItem().toString();if(st.equals("Assigned")&&mechanic.getSelectedItem()!=null){int mid=Integer.parseInt(mechanic.getSelectedItem().toString().split(" - ")[0]);dao.assignMechanic(id,mid);}else dao.updateStatus(id,st);UI.info(this,"Service updated.");load();}catch(Exception e){UI.error(this,"Update failed.");}}
}
