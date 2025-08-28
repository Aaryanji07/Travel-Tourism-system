package travel.management.system;

import java.awt.*;
import javax.swing.*;
import java.sql.*;
import java.awt.event.*;

public class AddCustomer extends JFrame implements ActionListener {
    JLabel labelusername,labelname;
    JComboBox comboid;
    JTextField tfnumber,tfcountry,tfaddress,tfemail,tfphone;
    JRadioButton rmale,rfemale;
    JButton add,back;
    AddCustomer(String username){
        setBounds(430,200,850,550);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        //for username
        JLabel lblusername = new JLabel("username");
        lblusername.setBounds(30,50,150,25);
//        lblusername.setFont(new Font("SAN_SERIF",Font.PLAIN,20));
        add(lblusername);
        
          //for username
        labelusername = new JLabel();
        labelusername.setBounds(220,50,150,25);
//        labelusername.setFont(new Font("SAN_SERIF",Font.PLAIN,20));
        add(labelusername);
        
        //for id
        JLabel lblid = new JLabel("ID");
        lblid.setBounds(30,90,150,25);
//        lblid.setFont(new Font("SAN_SERIF",Font.PLAIN,20));
        add(lblid);
        
        comboid = new JComboBox(new String[]{"Passport", "Aadhar Card","Pan Card", "Ration Card"});
        comboid.setBounds(220,90,150,25);
        comboid.setBackground(Color.WHITE);
        add(comboid);
        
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
        labelname = new JLabel();
        labelname.setBounds(220,170,150,25);
//        labelname.setFont(new Font("SAN_SERIF",Font.PLAIN,20));
        add(labelname);
        
          //for Gender
        JLabel lblgender = new JLabel("Gender");
        lblgender.setBounds(30,210,150,25);
//        lblgender.setFont(new Font("SAN_SERIF",Font.PLAIN,20));
        add(lblgender);
        
        //radio button
        rmale = new JRadioButton("Male");
        rmale.setBounds(220,210,70,25);
        rmale.setBackground(Color.WHITE);
        add(rmale);
        
        rfemale = new JRadioButton("female");
        rfemale.setBounds(300,210,70,25);
        rfemale.setBackground(Color.WHITE);
        add(rfemale);
        
        //single selection of radio button
        ButtonGroup bg = new ButtonGroup();
        bg.add(rmale);
        bg.add(rfemale);
        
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
        add = new JButton("Add");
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
        
            ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/newcustomer.jpg"));
      Image i2 = i1.getImage().getScaledInstance(400, 500, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(400,40,450,420);
        add(image);
        
        try{
            Conn c =new Conn();
           ResultSet rs= c.s.executeQuery("Select * from account where username='"+username+"' ");
          while(rs.next()){
              labelusername.setText(rs.getString("username"));
              labelname.setText(rs.getString("name"));
          }
        }catch(Exception e){
            e.printStackTrace();
        }
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==add){
            String username=labelusername.getText();
            String id=(String)comboid.getSelectedItem();
            String number=tfnumber.getText();
            String name=labelname.getText();
            String gender=null;
            if(rmale.isSelected()){
                gender="Male";
            }else{
                gender="Female";
            }
            String country = tfcountry.getText();
            String address=tfaddress.getText();
            String phone=tfphone.getText();
            String email=tfemail.getText();
            
            try{
                Conn c=new Conn();
                String query="insert into customer values('"+username+"', '"+id+"', '"+number+"', '"+name+"', '"+gender+"', '"+country+"', '"+address+"', '"+phone+"', '"+email+"')";
                c.s.executeUpdate(query);
                
                JOptionPane.showMessageDialog(null, "Customer Details Added Successfully");
                setVisible(false);
            }catch(Exception e){
                 e.printStackTrace();
            }
        }else{
            setVisible(false);
        }
    }
 public static void main(String[] args){
     new AddCustomer("Aaryan");
 }   
}
