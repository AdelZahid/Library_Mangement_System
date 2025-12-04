/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package bank.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 *
 * @author adelz
 */
public class AddorSearch extends JFrame implements ActionListener {

           JButton Search,Add;
           
    public AddorSearch() {
         
        setTitle("LIBRARY MANAGEMENT SYSTEM");
        setLayout(null);
        
         JLabel fromnum=new JLabel("SEARCH OR ADD BOOKS");
        fromnum.setFont(new Font("Raleway",Font.BOLD,38));
        fromnum.setBounds(40, 40, 600, 40);
        add(fromnum);
    
          ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/SE001.png"));
         Image I1=i1.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
          ImageIcon i2=new ImageIcon(I1);
         JLabel lable1=new JLabel(i2);
         lable1.setBounds(50, 200, 200, 200);
         add(lable1);
         
         ImageIcon i11=new ImageIcon(ClassLoader.getSystemResource("icons/AD001.png"));
         Image I11=i11.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
          ImageIcon i22=new ImageIcon(I11);
         JLabel lable11=new JLabel(i22);
         lable11.setBounds(350, 200, 200, 200);
         add(lable11);
        
          Search= new JButton("SEARCH");
        Search.setBackground(Color.BLACK);
        Search.setForeground(Color.WHITE);
        Search.setBounds(80, 450, 100, 30);
        Search.addActionListener(this);
        add(Search);
        
        
        Add= new JButton("ADD");
        Add.setBackground(Color.BLACK);
        Add.setForeground(Color.WHITE);
        Add.setBounds(380, 450, 100, 30);
        Add.addActionListener(this);
        add(Add);
        
         getContentPane().setBackground(Color.white);
        setSize(600,600);
        setVisible(true);
        setLocation(350,200);
    }

    
    public static void main(String args[]) {
        new AddorSearch().setVisible(true);
        
        
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource().equals(Search))
        {
            setVisible(false);
              java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new FirstConsolePage().setVisible(true);
            }
        });
        }else if(e.getSource().equals(Add))
        {
            setVisible(false);
            
        JFrame panelFrame = new JFrame("Panel Display");
         JPanel panel = new BookAdd(panelFrame);
        // Add the panel to the JFrame
        panelFrame.setContentPane(panel);
        // Set frame properties
        panelFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        panelFrame.pack();
        panelFrame.setLocationRelativeTo(null); // Center the frame on the screen
        panelFrame.setVisible(true);
            
        }
    }
}
