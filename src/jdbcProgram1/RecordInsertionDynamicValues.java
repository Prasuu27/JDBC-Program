package jdbcProgram1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class RecordInsertionDynamicValues {
	static final String jdbcurl="jdbc:mysql://localhost:3306/coding";
	static final String username="root";
	static final String password="Pr@sanna27";
	public static void main(String args[]) {
		
		 try(Connection connection=
				  DriverManager.getConnection(jdbcurl,username, password);
			      Statement statement=connection.createStatement() ){
			 Scanner scanner=new Scanner(System.in);
			 System.out.println("Enter Employee Number");
			 int number =scanner.nextInt();
			 System.out.println("Enter Employee Name");
			 String name =scanner.next();
			 System.out.println("Enter Employee Salary");
			 double salary =scanner.nextDouble();
			 System.out.println("Enter Employee Address");
			 String address =scanner.next();
			 String sqlQuery="insert into employee(eno,ename,esal,eaddr)"
					 +"values("+number+",'"+name+"',"+salary+",'"+address+"')"; 
		     int rowsAffected=statement.executeUpdate(sqlQuery);
					 
		     if(rowsAffected==1) {
						 System.out.println("Record inserted successfully");
		     }else {
				 System.out.println("Record insertion failure");
		     }
		     }catch(SQLException e) {
		    	  e.printStackTrace();
		      }
		     
		 }

}


