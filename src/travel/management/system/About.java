package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class About extends JFrame implements ActionListener{
    About(){
        setBounds(600,200,500,550);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        
        JLabel l1=new JLabel("About");
        l1.setBounds(200,10,100,40);
        l1.setForeground(Color.RED);
        l1.setFont(new Font("Tahoma",Font.PLAIN, 20));
        add(l1);
        
        String s="About Project       \n"+
            "The Travel Management System is a comprehensive software "
            + "solution designed to simplify and automate the process of planning, booking, "
            + "and managing travel services. It allows users to search for destinations, "
            + "book hotels, reserve flights, and manage holiday packages in an efficient "
            + "and user-friendly way. The system is particularly useful for travel agencies, "
            + "corporate offices, and individual travelers who want to save time and avoid "
            + "manual paperwork. A key feature of this system is its ability to store and "
            + "manage customer details, including personal information, booking history, "
            + "and payment records, in a secure database. The Travel Management System "
            + "also integrates payment gateways, making it easier for customers to pay "
            + "online through credit card, debit card, or mobile wallet services. For "
            + "administrators, the system provides modules to monitor bookings, calculate "
            + "pricing, and generate invoices. By using this platform, users can compare "
            + "different hotels, packages, and services, ensuring they get the best deals "
            + "for their trips. Overall, the Travel Management System improves accuracy, "
            + "saves time, reduces costs, and enhances customer satisfaction, making it an "
            + "essential tool in the modern travel industry.";
        
        TextArea area = new TextArea(s,10,40,Scrollbar.VERTICAL);
        area.setEditable(false);
        area.setBounds(20,100,450,300);
        add(area);
        
              //button
       JButton back = new JButton("Back");
        back.setBounds(200,420,100,25);
//        back.setBackground(Color.BLACK);
//        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);
//        
        
        setVisible(true);
    }
    
     public void actionPerformed(ActionEvent ae){
        setVisible(false);
       
    }
    
    public static void main(String[] args){
        new About();
    }
}
