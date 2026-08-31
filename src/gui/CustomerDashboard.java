package gui;

import javax.swing.*;
import java.awt.*;

public class CustomerDashboard extends JFrame {
    private final int customerId;
    public CustomerDashboard(int id){
        customerId=id;setTitle("Customer Dashboard");setSize(1050,680);setDefaultCloseOperation(EXIT_ON_CLOSE);UI.center(this);
        JPanel root=new JPanel(new BorderLayout());root.setBackground(UI.LIGHT);
        JPanel top=new JPanel(new BorderLayout());top.setBackground(UI.NAVY);top.setBorder(BorderFactory.createEmptyBorder(15,25,15,25));JLabel t=new JLabel("CUSTOMER DASHBOARD  •  ID: "+id);t.setFont(UI.TITLE);t.setForeground(Color.WHITE);top.add(t,BorderLayout.WEST);JButton logout=UI.button("Logout");logout.addActionListener(e->{new LoginFrame().setVisible(true);dispose();});top.add(logout,BorderLayout.EAST);root.add(top,BorderLayout.NORTH);
        JPanel grid=new JPanel(new GridLayout(2,2,20,20));grid.setOpaque(false);grid.setBorder(BorderFactory.createEmptyBorder(40,70,40,70));
        card(grid,"🔧 Book Service",()->new ServiceBooking(this,false,id).setVisible(true));
        card(grid,"📍 Track Service Status",()->new ServiceTracking(this,false,id).setVisible(true));
        card(grid,"₹ View Bills",()->new BillingFrame(this,false,id).setVisible(true));
        card(grid,"📜 Service History",()->new ServiceBooking(this,false,id).setVisible(true));
        root.add(grid,BorderLayout.CENTER);add(root);
    }
    private void card(JPanel p,String s,Runnable r){JPanel c=UI.card();JLabel l=new JLabel(s,SwingConstants.CENTER);l.setFont(new Font("Segoe UI",Font.BOLD,19));l.setForeground(UI.NAVY);c.add(l,BorderLayout.CENTER);JButton b=UI.button("OPEN");b.addActionListener(e->r.run());c.add(b,BorderLayout.SOUTH);p.add(c);}
}
