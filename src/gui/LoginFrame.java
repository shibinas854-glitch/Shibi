package gui;

import dao.LoginDAO;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private final JTextField user=new JTextField();
    private final JPasswordField pass=new JPasswordField();
    private final JComboBox<String> role=new JComboBox<>(new String[]{"Admin","Customer"});

    public LoginFrame(){
        UI.theme(); setTitle("Vehicle Service Management System");setSize(900,560);setDefaultCloseOperation(EXIT_ON_CLOSE);UI.center(this);
        JPanel root=new JPanel(new GridLayout(1,2));root.setBackground(UI.NAVY);
        JPanel left=new JPanel(new GridBagLayout());left.setBackground(UI.NAVY);
        JLabel brand=new JLabel("<html><div style='text-align:center'><font size='7'>V</font><br><font size='6'>Vehicle Service</font><br><font size='5'>Management System</font></div></html>");
        brand.setForeground(Color.WHITE);left.add(brand);root.add(left);
        JPanel right=new JPanel(new GridBagLayout());right.setBackground(UI.LIGHT);
        JPanel card=UI.card();card.setPreferredSize(new Dimension(390,360));
        JLabel title=new JLabel("Welcome Back",SwingConstants.CENTER);title.setFont(UI.TITLE);title.setForeground(UI.NAVY);card.add(title,BorderLayout.NORTH);
        JPanel form=new JPanel(new GridLayout(6,1,8,8));form.setOpaque(false);
        form.add(new JLabel("Login as"));form.add(role);form.add(new JLabel("Username / Email"));form.add(user);form.add(new JLabel("Password"));form.add(pass);card.add(form,BorderLayout.CENTER);
        JButton login=UI.button("LOGIN");login.addActionListener(e->login());card.add(login,BorderLayout.SOUTH);right.add(card);root.add(right);add(root);
        getRootPane().setDefaultButton(login);
    }
    private void login(){
        String u=user.getText().trim(),p=new String(pass.getPassword());int id;
        if(u.isBlank()||p.isBlank()){UI.error(this,"Please enter username/email and password.");return;}
        if(role.getSelectedItem().equals("Admin")){
            id=new LoginDAO().authenticateAdmin(u,p); if(id>0){new AdminDashboard().setVisible(true);dispose();}else UI.error(this,"Invalid admin credentials.");
        }else{
            id=new LoginDAO().authenticateCustomer(u,p); if(id>0){new CustomerDashboard(id).setVisible(true);dispose();}else UI.error(this,"Invalid customer credentials.");
        }
    }
}
