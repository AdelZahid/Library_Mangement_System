/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package bank.management.system;
import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.sql.SQLException;

public class Login extends JFrame implements ActionListener {
    JButton login,singup,Clear;
    JTextField userText;
    JPasswordField PassText;
     
     
    Login()
    {
        setTitle("LIBRARY MANAGEMENT SYSTEM");
        setLayout(null);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/digital-library.png"));
        Image I1=i1.getImage().getScaledInstance(150,150,Image.SCALE_DEFAULT);
        ImageIcon i2=new ImageIcon(I1);
        JLabel lable1=new JLabel(i2);
        lable1.setBounds(30, 10, 150, 150);
        add(lable1);
        
        
        
        
        JLabel text= new JLabel("WELCOME TO ONLINE LIBRARY");
        text.setFont(new Font("Time New Roman",Font.BOLD,38));
        text.setBounds(210, 40,650 , 40);
        add(text);
        
        JLabel UserName= new JLabel("USER NAME");
        UserName.setFont(new Font("Time New Roman",Font.BOLD,20));
        UserName.setBounds(210, 180,300 , 40);
        add(UserName);
         userText= new JTextField();
        userText.setBounds(350, 190, 200, 30);
        add(userText);
        
        
        JLabel Password= new JLabel("PASSWORD");
        Password.setFont(new Font("Time New Roman",Font.BOLD,20));
        Password.setBounds(210, 260,300 , 40);
        add(Password);
          PassText= new JPasswordField();
        PassText.setBounds(350, 270, 200, 30);
        add(PassText);
        
         login= new JButton("LOGIN");
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.setBounds(350, 340, 80, 30);
        login.addActionListener(this);
        add(login);
        
        
         Clear= new JButton("CLEAR");
        Clear.setBackground(Color.BLACK);
        Clear.setForeground(Color.WHITE);
        Clear.setBounds(470, 340, 80, 30);
        Clear.addActionListener(this);
        add(Clear);
        
          ImageIcon i11=new ImageIcon(ClassLoader.getSystemResource("icons/005.jpg"));
        Image I2=i11.getImage().getScaledInstance(150,150,Image.SCALE_DEFAULT);
        ImageIcon i22=new ImageIcon(I2);
        JLabel lable2=new JLabel(i22);
        lable2.setBounds(700, 180, 150, 150);
        add(lable2);
        
          singup= new JButton("SINGUP");
        singup.setBackground(Color.BLACK);
        singup.setForeground(Color.WHITE);
        singup.setBounds(735, 340, 80, 30);
        singup.addActionListener(this);
        add(singup);
        
        getContentPane().setBackground(Color.white);
        setSize(1000,500);
        setVisible(true);
        setLocation(350,200);
    }
          @Override
    public void actionPerformed(ActionEvent e) {
        String usname= userText.getText();
        String pass= PassText.getText();
            
        if(e.getSource()==Clear)
        {
            userText.setText(null);
            PassText.setText(null);
            
        }else if(e.getSource().equals(login)){
            if(usname.equals(""))
            {
                JOptionPane.showMessageDialog(null, "Username is Required");
            } 
            else if(pass.equals(""))
            {
                JOptionPane.showMessageDialog(null, "Password is Required");
            }
            else{
                ConnecTion c = new ConnecTion();
                String query = "select * from Setpass where usname = '"+usname+"' and pass = '"+pass+"'";
                try {
                    ResultSet rs= c.s.executeQuery(query);
                    if(rs.next())
                    {
                        setVisible(false);
                        new AddorSearch();
                    }else{
                        JOptionPane.showMessageDialog(null, "Username or Password dosent matches");
                    }
                    
                } catch (Exception ee) {
                    System.out.println(ee);
                }
                    
    
                
            }
           
            
        
            
        }else if(e.getSource().equals(singup))
            
        {
            setVisible(false);
            new SingupOne().setVisible(true); 
        }
        
    }
    public static void main(String args[]) {
         new Login();
    }

   
}
