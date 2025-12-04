/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bank.management.system;

import java.sql.*;
public class ConnecTion {
    Connection c;
    Statement s;
    public ConnecTion()
    {
        try{
          
            c = DriverManager.getConnection("jdbc:mysql:///bankmanagementSystem","root","Adel.cse057");
            s= c.createStatement();
        }catch(Exception e)
        {
            System.out.println(e);
        }
    }

   
}
