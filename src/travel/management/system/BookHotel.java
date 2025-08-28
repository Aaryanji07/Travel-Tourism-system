package travel.management.system;

import java.awt.*;
import javax.swing.*;
import java.sql.*;
import java.awt.event.*;

public class BookHotel extends JFrame implements ActionListener{
    Choice chotel,cac,cfood;
    JTextField tfperson,tfdays,tfac,tffood;
    String username;
    JLabel lblusername,labelid,labelnumber,labelphone,labelprice;
    JButton checkprice,bookpackage,back;
    
    BookHotel(String username){
        this.username=username;
        setBounds(350,200,1100,600);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
            JLabel text=new JLabel("BOOK HOTEL");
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
     
      JLabel lblpackage=new JLabel("Select HOTEL");
              lblpackage.setFont(new Font("Tahoma",Font.PLAIN,16));
     lblpackage.setBounds(40,110,150,25);
     add(lblpackage);
     
     chotel =new Choice();
     chotel.setBounds(250,110,200,20);
     add(chotel);
     
     try{
         Conn c=new Conn();
         ResultSet rs=c.s.executeQuery("Select * from hotel");
         while(rs.next()){
             chotel.add(rs.getString("name"));
         }
     }catch(Exception e){
         e.printStackTrace();
     }
     
      JLabel lblperson=new JLabel("Total Persons");
      lblperson.setFont(new Font("Tahoma",Font.PLAIN,16));
     lblperson.setBounds(40,150,150,25);
     add(lblperson);
     
     tfperson =new JTextField("1");
     tfperson.setBounds(250,150,200,25);
     add(tfperson);
     
        
      JLabel lbldays=new JLabel("No. of days");
      lbldays.setFont(new Font("Tahoma",Font.PLAIN,16));
     lbldays.setBounds(40,190,150,25);
     add(lbldays);
     
     tfdays =new JTextField("1");
     tfdays.setBounds(250,190,200,25);
     add(tfdays);
     
      JLabel lblac=new JLabel("AC/ Non-Ac");
      lblac.setFont(new Font("Tahoma",Font.PLAIN,16));
     lblac.setBounds(40,230,150,25);
     add(lblac);
     
       cac =new Choice();
       cac.add("AC");
       cac.add("Non-Ac");
     cac.setBounds(250,230,200,20);
     add(cac);
     
     tfac =new JTextField("1");
     tfac.setBounds(250,230,200,25);
     add(tfac);
     
        JLabel lblfood=new JLabel("Food Included");
      lblfood.setFont(new Font("Tahoma",Font.PLAIN,16));
     lblfood.setBounds(40,270,150,25);
     add(lblfood);
     
       cfood =new Choice();
       cfood.add("Yes");
       cfood.add("No");
     cfood.setBounds(250,270,200,20);
     add(cfood);
     
     tffood =new JTextField("1");
     tffood.setBounds(250,150,200,25);
     add(tffood);
     
      JLabel lblid=new JLabel("ID");
            lblid.setFont(new Font("Tahoma",Font.PLAIN,16));
     lblid.setBounds(40,310,310,20);
     add(lblid);
     
      labelid=new JLabel();
     labelid.setBounds(250,310,200,25);
     add(labelid);
     
        JLabel lblnumber=new JLabel("Number");
        lblnumber.setFont(new Font("Tahoma",Font.PLAIN,16));
     lblnumber.setBounds(40,350,150,25);
     add(lblnumber);
     
       labelnumber=new JLabel();
     labelnumber.setBounds(250,350,150,25);
     add(labelnumber);
     
     
        labelphone=new JLabel("Phone");
            labelphone.setFont(new Font("Tahoma",Font.PLAIN,16));
     labelphone.setBounds(40,390,150,20);
     add(labelphone);
     
      labelphone=new JLabel();
     labelphone.setBounds(250,390,200,25);
     add(labelphone);
     
         labelprice=new JLabel("Total Price");
        labelprice.setFont(new Font("Tahoma",Font.PLAIN,16));
     labelprice.setBounds(40,430,150,25);
     add(labelprice);
     
       labelprice=new JLabel();
     labelprice.setBounds(250,430,150,25);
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
        checkprice.setBounds(60,490,120,25);
        checkprice.setBackground(Color.BLACK);
        checkprice.setForeground(Color.WHITE);
//        checkprice.setFont(new Font("Tahoma",Font.BOLD,14));
        checkprice.addActionListener(this);
        add(checkprice);
         //button
        bookpackage = new JButton("Book Hotel");
        bookpackage.setBounds(200,490,120,25);
        bookpackage.setBackground(Color.BLACK);
        bookpackage.setForeground(Color.WHITE);
//        bookpackage.setFont(new Font("Tahoma",Font.BOLD,14));
        bookpackage.addActionListener(this);
        add(bookpackage);
     
      //button
        back = new JButton("Back");
        back.setBounds(340,490,120,25);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
//        back.setFont(new Font("Tahoma",Font.BOLD,14));
        back.addActionListener(this);
        add(back);
        
          ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/book.jpg"));
        Image i2 = i1.getImage().getScaledInstance(600,400,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(500,50,500,300);
        add(image); 
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==checkprice){
            try{
            Conn c=new Conn();
            ResultSet rs = c.s.executeQuery("Select * from hotel where name='"+chotel.getSelectedItem()+"'");
            while(rs.next()){
                int cost=Integer.parseInt(rs.getString("costperperson"));
                int food=Integer.parseInt(rs.getString("foodinclude"));
                int ac=Integer.parseInt(rs.getString("acroom"));
                
                int persons= Integer.parseInt(tfperson.getText());
                int days=Integer.parseInt(tfdays.getText());
                
                String acselected=cac.getSelectedItem();
                String foodselected=cfood.getSelectedItem();
                
                if(persons+days>0){
                         int total=0;
                         
                         total+=acselected.equals("AC") ? ac : 0;//perperosn
                         total +=foodselected.equals("Yes") ? food : 0;//perperosn
                         total+=cost;//perperosn
                         total=total+persons*days;
                         labelprice.setText("Rs " + total);
                }else{
                    JOptionPane.showMessageDialog(null,"Please enter a valid number");
                }
            }
            }catch(Exception e){
                e.printStackTrace();
            }
        }else if(ae.getSource()==bookpackage){
            try{
                Conn c=new Conn();
c.s.executeUpdate("insert into bookhotel values('"
    + lblusername.getText() + "', '"
    + chotel.getSelectedItem() + "', '"
    + tfperson.getText() + "', '"
    + tfdays.getText() + "', '"
    + cac.getSelectedItem() + "', '"
    + cfood.getSelectedItem() + "', '"
    + labelid.getText() + "', '"
    + labelphone.getText() + "', '"
    + labelprice.getText() + "')");

                JOptionPane.showMessageDialog(null, "Hotel Booked Successfully");
                setVisible(false);
            }catch (Exception e){
                e.printStackTrace();
            }
        }else{
            setVisible(false);
        }
    }    
    

public static void main(String[] args){
    new BookHotel("Aaryan");
}    
}
