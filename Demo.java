package demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Demo {
   public static void main(String args[]) throws ClassNotFoundException,SQLException{
	  
	   Class.forName("com.mysql.cj.jdbc.Driver");
	   
	  Connection cn = DriverManager.getConnection("jdbc:mysql://localhost:3306/kalyanijadhav","root","Kalyani@12345");
  
	   System.out.println("connection done");
	    Statement st = cn.createStatement();
	   // st.executeUpdate("create database kalyanijadhav");
	    st.executeUpdate("create table Student123(id int ,name varchar(8),marks int)");
	    System.out.println("db created");
        st.executeUpdate("insert into Student123 values (1, 'kalyani',89),(2,'nisha',90)"); 
	   //
	    
	   
   }
}
