package travel.management.system;

import java.awt.*;
import javax.swing.*;
import java.sql.*;
import java.awt.event.*;

public class BookPackage extends JFrame implements ActionListener{
    Choice cpackage;
    JTextField tfperson;
    String username;
    JLabel lblusername,labelid,labelnumber,labelphone,labelprice;
    JButton checkprice,bookpackage,back;
    
    BookPackage(String username){
        this.username=username;
        setBounds(350,200,1000,500);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
            JLabel text=new JLabel("BOOK PACKAGE");
     text.setBounds(100,10,200,30);
     text.setFont(new Font("Tahoma",Font.BOLD,20));
     add(text);
        
        
        lblusername=new JLabel("username");
        lblusername.setFont(new Font("Tahoma",Font.PLAIN,16));
     lblusername.setBounds(40,70,100,20);
     add(lblusername);
     
       lblusername=new JLabel();
              lblusername.setFont(new Font("Tahoma",Font.PLAIN,16));
     lblusername.setBounds(250,70,200,20);
     add(lblusername);
     
      JLabel lblpackage=new JLabel("Select Package");
              lblpackage.setFont(new Font("Tahoma",Font.PLAIN,16));
     lblpackage.setBounds(40,110,150,25);
     add(lblpackage);
     
     cpackage =new Choice();
     cpackage.add("Gold Package");
     cpackage.add("Silver Package");
     cpackage.add("Bronze Package");
     cpackage.setBounds(250,110,200,20);
     add(cpackage);
     
      JLabel lblperson=new JLabel("Total Persons");
      lblperson.setFont(new Font("Tahoma",Font.PLAIN,16));
     lblperson.setBounds(40,150,150,25);
     add(lblperson);
     
     tfperson =new JTextField("1");
     tfperson.setBounds(250,150,200,25);
     add(tfperson);
     
      JLabel lblid=new JLabel("ID");
            lblid.setFont(new Font("Tahoma",Font.PLAIN,16));
     lblid.setBounds(40,190,150,20);
     add(lblid);
     
      labelid=new JLabel();
     labelid.setBounds(250,190,200,25);
     add(labelid);
     
        JLabel lblnumber=new JLabel("Number");
        lblnumber.setFont(new Font("Tahoma",Font.PLAIN,16));
     lblnumber.setBounds(40,230,150,25);
     add(lblnumber);
     
       labelnumber=new JLabel();
     labelnumber.setBounds(250,230,150,25);
     add(labelnumber);
     
     
        labelphone=new JLabel("Phone");
            labelphone.setFont(new Font("Tahoma",Font.PLAIN,16));
     labelphone.setBounds(40,270,150,20);
     add(labelphone);
     
      labelphone=new JLabel();
     labelphone.setBounds(250,270,200,25);
     add(labelphone);
     
         labelprice=new JLabel("Total Price");
        labelprice.setFont(new Font("Tahoma",Font.PLAIN,16));
     labelprice.setBounds(40,310,150,25);
     add(labelprice);
     
       labelprice=new JLabel();
     labelprice.setBounds(250,310,150,25);
     add(labelprice);
     
          try{
            Conn conn = new Conn();
            String query="select * from customer where username= '"+username+"' ";
            ResultSet rs=conn.s.executeQuery(query);
            while(rs.next()){
                lblusername.setText(rs.getString("username"));
                labelid.setText(rs.getString("id"));
                 labelnumber.setText(rs.getString("number"));
                labelphone.setText(rs.getString("phone"));
                
            }
        }catch(Exception e){
            e.printStackTrace();
        }
           //button
        checkprice = new JButton("Check Price");
        checkprice.setBounds(60,380,120,25);
        checkprice.setBackground(Color.BLACK);
        checkprice.setForeground(Color.WHITE);
//        checkprice.setFont(new Font("Tahoma",Font.BOLD,14));
        checkprice.addActionListener(this);
        add(checkprice);
         //button
        bookpackage = new JButton("Book Package");
        bookpackage.setBounds(200,380,120,25);
        bookpackage.setBackground(Color.BLACK);
        bookpackage.setForeground(Color.WHITE);
//        bookpackage.setFont(new Font("Tahoma",Font.BOLD,14));
        bookpackage.addActionListener(this);
        add(bookpackage);
     
      //button
        back = new JButton("Back");
        back.setBounds(340,380,120,25);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
//        back.setFont(new Font("Tahoma",Font.BOLD,14));
        back.addActionListener(this);
        add(back);
        
          ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/bookpackage.jpg"));
        Image i2 = i1.getImage().getScaledInstance(500,300,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(550,50,500,300);
        add(image); 
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==checkprice){
            String pack=cpackage.getSelectedItem();
            int cost =0;
            if(pack.equals("Gold Package")){
             cost+=32000;   
            }else if(pack.equals("Silver Package")){
                cost+=25000;
            }else{
                cost+=12000;
            }
             int persons = Integer.parseInt(tfperson.getText());
             cost *=persons;
             labelprice.setText("Rs " +cost);
        }else if(ae.getSource()==bookpackage){
            try{
                Conn c=new Conn();
c.s.executeUpdate("insert into bookpackage values('"+lblusername.getText()+"', '"+cpackage.getSelectedItem()+"', '"+tfperson.getText()+"', '"+labelid.getText()+"', '"+labelnumber.getText()+"', '"+labelphone.getText()+"', '"+labelprice.getText()+"')");
                 
                JOptionPane.showMessageDialog(null, "Package Booked Successfully");
                setVisible(false);
            }catch (Exception e){
                e.printStackTrace();
            }
        }else{
            setVisible(false);
        }
    }    
    

public static void main(String[] args){
    new BookPackage("Aaryan");
}    
}
