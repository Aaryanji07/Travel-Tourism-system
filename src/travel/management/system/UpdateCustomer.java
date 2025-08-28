package travel.management.system;

import java.awt.*;
import javax.swing.*;
import java.sql.*;
import java.awt.event.*;

public class UpdateCustomer extends JFrame implements ActionListener {
    JLabel Labelusername,Labelname;
    JTextField tfnumber,tfcountry,tfaddress,tfemail,tfphone,tfid,tfgender;
//    JRadioButton rmale,rfemale;
    JButton add,back;
    UpdateCustomer(String username){
        setBounds(500,200,850,550);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
          
        JLabel text = new JLabel("UPDATE CUSTOMER DETAILS");
        text.setBounds(50,0,300,25);
        text.setFont(new Font("Tahoma",Font.PLAIN,20));
        add(text);
        
        //for username
        JLabel lblusername = new JLabel("username");
        lblusername.setBounds(30,50,150,25);
//        lblusername.setFont(new Font("SAN_SERIF",Font.PLAIN,20));
        add(lblusername);
        
          //for username
        Labelusername = new JLabel();
        Labelusername.setBounds(220,50,150,25);
//        Labelusername.setFont(new Font("SAN_SERIF",Font.PLAIN,20));
        add(Labelusername);
        
        //for id
        JLabel lblid = new JLabel("ID");
        lblid.setBounds(30,90,150,25);
//        lblid.setFont(new Font("SAN_SERIF",Font.PLAIN,20));
        add(lblid);
        
         
        tfid = new JTextField();
        tfid.setBounds(220,90,150,25);
//        tfid.setBorder(BorderFactory.createEmptyBorder());
        add(tfid);
        
         //for number
        JLabel lblnumber = new JLabel("Number");
        lblnumber.setBounds(30,130,150,25);
//        lblnumber.setFont(new Font("SAN_SERIF",Font.PLAIN,20));
        add(lblnumber);
        
           //for number box
        tfnumber = new JTextField();
        tfnumber.setBounds(220,130,150,25);
//        tfnumber.setBorder(BorderFactory.createEmptyBorder());
        add(tfnumber);
        
        //for name
        JLabel lblname = new JLabel("Name");
        lblname.setBounds(30,170,150,25);
//        lblname.setFont(new Font("SAN_SERIF",Font.PLAIN,20));
        add(lblname);
        
          //for name
        Labelname = new JLabel();
        Labelname.setBounds(220,170,150,25);
//        Labelname.setFont(new Font("SAN_SERIF",Font.PLAIN,20));
        add(Labelname);
        
          //for Gender
        JLabel lblgender = new JLabel("Gender");
        lblgender.setBounds(30,210,150,25);
//        lblgender.setFont(new Font("SAN_SERIF",Font.PLAIN,20));
        add(lblgender);
        
           //for country box
        tfgender = new JTextField();
        tfgender.setBounds(220,210,150,25);
//        tfcountry.setBorder(BorderFactory.createEmptyBorder());
        add(tfgender);
        
            //for country
        JLabel lblcountry = new JLabel("Country");
        lblcountry.setBounds(30,250,150,25);
//        lblcountry.setFont(new Font("SAN_SERIF",Font.PLAIN,20));
        add(lblcountry);
        
           //for country box
        tfcountry = new JTextField();
        tfcountry.setBounds(220,250,150,25);
//        tfcountry.setBorder(BorderFactory.createEmptyBorder());
        add(tfcountry);
        
            //for address
        JLabel lbladdress = new JLabel("Address");
        lbladdress.setBounds(30,290,150,25);
//        lbladdress.setFont(new Font("SAN_SERIF",Font.PLAIN,20));
        add(lbladdress);
        
           //foraddress box
        tfaddress = new JTextField();
        tfaddress.setBounds(220,290,150,25);
//        tfaddress.setBorder(BorderFactory.createEmptyBorder());
        add(tfaddress);
        
              //for country
        JLabel lblphone = new JLabel("Phone");
        lblphone.setBounds(30,330,150,25);
//        lblphone.setFont(new Font("SAN_SERIF",Font.PLAIN,20));
        add(lblphone);
        
           //for country box
        tfphone = new JTextField();
        tfphone.setBounds(220,330,150,25);
//        tfphone.setBorder(BorderFactory.createEmptyBorder());
        add(tfphone);
        
            //for address
        JLabel lblemail = new JLabel("Email");
        lblemail.setBounds(30,370,150,25);
//        lblemail.setFont(new Font("SAN_SERIF",Font.PLAIN,20));
        add(lblemail);
        
           //foraddress box
        tfemail = new JTextField();
        tfemail.setBounds(220,370,150,25);
//        tfemail.setBorder(BorderFactory.createEmptyBorder());
        add(tfemail);
        
         //button
        add = new JButton("update");
        add.setBounds(70,430,100,25);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
//        retrieve.setFont(new Font("Tahoma",Font.BOLD,14));
        add.addActionListener(this);
        add(add);
        
         //button
        back = new JButton("Back");
        back.setBounds(220,430,100,25);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
//        back.setFont(new Font("Tahoma",Font.BOLD,14));
        back.addActionListener(this);
        add(back);
        
            ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/update.png"));
      Image i2 = i1.getImage().getScaledInstance(400, 300, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(400,100,450,300);
        add(image);
        
        try{
            Conn c =new Conn();
           ResultSet rs= c.s.executeQuery("Select * from customer where username='"+username+"'");
          while(rs.next()){
              Labelusername.setText(rs.getString("username"));
              Labelname.setText(rs.getString("name"));
              tfid.setText(rs.getString("id"));
              tfnumber.setText(rs.getString("number"));
              tfgender.setText(rs.getString("gender"));
              tfcountry.setText(rs.getString("country"));
              tfaddress.setText(rs.getString("address"));
              tfphone.setText(rs.getString("phone"));
              tfemail.setText(rs.getString("email"));

          }
        }catch(Exception e){
            e.printStackTrace();
        }
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==add){
            String username=Labelusername.getText();
            String id=tfid.getText();
            String number=tfnumber.getText();
            String name=Labelname.getText();
            String gender=tfgender.getText();
            String country = tfcountry.getText();
            String address=tfaddress.getText();
            String phone=tfphone.getText();
            String email=tfemail.getText();
            
            try{
                Conn c=new Conn();
                String query="update customer set username='"+username+"',id= '"+id+"',number= '"+number+"',name= '"+name+"',gender= '"+gender+"',country= '"+country+"',address= '"+address+"',phone= '"+phone+"',email= '"+email+"'";
                c.s.executeUpdate(query);
                
                JOptionPane.showMessageDialog(null, "Customer Details Updated Successfully");
                setVisible(false);
            }catch(Exception e){
                 e.printStackTrace();
            }
        }else{
            setVisible(false);
        }
    }
 public static void main(String[] args){
     new UpdateCustomer("Aaryan");
 }   
}
