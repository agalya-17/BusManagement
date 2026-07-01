package com.wipro.bus.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
   private static Connection con;
   
   public static Connection getDBConnection() {
	   if(con==null) {
		   try {
			   Class.forName("oracle.jdbc.driver.OracleDriver");

			  con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE","test","test");
			  
		   }
		   catch(ClassNotFoundException e)
		   {
		       e.printStackTrace();
		   }
		   catch(SQLException e)
		   {
			   System.out.println(e);
		   }
	   }
	return con;
   }
}
