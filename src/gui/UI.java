package gui;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public final class UI {
    public static final Color NAVY=new Color(12,30,55);
    public static final Color BLUE=new Color(27,91,153);
    public static final Color LIGHT=new Color(241,245,249);
    public static final Color WHITE=Color.WHITE;
    public static final Color TEXT=new Color(25,35,50);
    public static final Font TITLE=new Font("Segoe UI",Font.BOLD,25);
    public static final Font HEAD=new Font("Segoe UI",Font.BOLD,18);
    public static final Font BODY=new Font("Segoe UI",Font.PLAIN,14);

    private UI(){}
    public static void theme(){
        UIManager.put("Table.font",BODY); UIManager.put("Table.rowHeight",30);
        UIManager.put("TableHeader.font",new Font("Segoe UI",Font.BOLD,13));
        UIManager.put("Label.font",BODY); UIManager.put("Button.font",BODY);
        UIManager.put("TextField.font",BODY); UIManager.put("ComboBox.font",BODY);
    }
    public static JButton button(String text){
        JButton b=new JButton(text); b.setFont(new Font("Segoe UI",Font.BOLD,14));b.setForeground(WHITE);b.setBackground(BLUE);
        b.setFocusPainted(false);b.setBorder(new EmptyBorder(10,18,10,18));b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }
    public static JButton danger(String text){JButton b=button(text);b.setBackground(new Color(190,55,55));return b;}
    public static JPanel card(){JPanel p=new JPanel(new BorderLayout(10,10));p.setBackground(WHITE);p.setBorder(new CompoundBorder(new LineBorder(new Color(220,226,234),1,true),new EmptyBorder(18,18,18,18)));return p;}
    public static void center(JFrame f){f.setLocationRelativeTo(null);}
    public static JTable table(Object[][] data,Object[] cols){
        JTable t=new JTable(data,cols);t.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);t.setGridColor(new Color(225,230,236));t.setAutoCreateRowSorter(true);
        return t;
    }
    public static void field(JPanel p,String label,JComponent c){
        JPanel box=new JPanel(new BorderLayout(5,5));box.setOpaque(false);box.add(new JLabel(label),BorderLayout.NORTH);box.add(c,BorderLayout.CENTER);p.add(box);
    }
    public static void error(Component c,String msg){JOptionPane.showMessageDialog(c,msg,"Error",JOptionPane.ERROR_MESSAGE);}
    public static void info(Component c,String msg){JOptionPane.showMessageDialog(c,msg,"Vehicle Service Management",JOptionPane.INFORMATION_MESSAGE);}
}
