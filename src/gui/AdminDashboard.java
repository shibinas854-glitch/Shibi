package gui;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {
    public AdminDashboard(){
        UI.theme();setTitle("Admin Dashboard");setSize(1100,700);setDefaultCloseOperation(EXIT_ON_CLOSE);UI.center(this);
        JPanel root=new JPanel(new BorderLayout());root.setBackground(UI.LIGHT);
        JPanel top=new JPanel(new BorderLayout());top.setBackground(UI.NAVY);top.setBorder(BorderFactory.createEmptyBorder(15,25,15,25));
        JLabel t=new JLabel("ADMIN DASHBOARD");t.setForeground(Color.WHITE);t.setFont(UI.TITLE);top.add(t,BorderLayout.WEST);
        JButton logout=UI.button("Logout");logout.addActionListener(e->{new LoginFrame().setVisible(true);dispose();});top.add(logout,BorderLayout.EAST);root.add(top,BorderLayout.NORTH);
        JPanel grid=new JPanel(new GridLayout(2,3,20,20));grid.setOpaque(false);grid.setBorder(BorderFactory.createEmptyBorder(35,45,35,45));
        addCard(grid,"👥","Manage Customers",()->new CustomerManagement(this).setVisible(true));
        addCard(grid,"🚗","Manage Vehicles",()->new VehicleManagement(this).setVisible(true));
        addCard(grid,"🔧","Mechanics",()->new MechanicManagement(this).setVisible(true));
        addCard(grid,"🛠","Manage Services",()->new ServiceBooking(this,true,0).setVisible(true));
        addCard(grid,"📍","Service Tracking",()->new ServiceTracking(this,true,0).setVisible(true));
        addCard(grid,"₹","Generate / View Bills",()->new BillingFrame(this,true,0).setVisible(true));
        root.add(grid,BorderLayout.CENTER);add(root);
    }
    private void addCard(JPanel p,String icon,String text,Runnable r){
        JPanel c=UI.card();JLabel i=new JLabel(icon+"  "+text,SwingConstants.CENTER);i.setFont(new Font("Segoe UI",Font.BOLD,18));i.setForeground(UI.NAVY);c.add(i,BorderLayout.CENTER);
        JButton b=UI.button("OPEN");b.addActionListener(e->r.run());c.add(b,BorderLayout.SOUTH);p.add(c);
    }
}
