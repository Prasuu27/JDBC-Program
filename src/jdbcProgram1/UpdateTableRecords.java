package jdbcProgram1;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;


public class UpdateTableRecords {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		Connection dbConn = null;
		Statement statement = null;
		ResultSet resultSet = null;
		try { 
			Class.forName("com.mysql.cj.jdbc.Driver");
			dbConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/coding","root","Pr@sanna27");
		    statement = dbConn.createStatement();
		    
		    System.out.print("Enter Employee number : ");
		    int employeenumber = sc.nextInt();
		    System.out.print("Enter new Salary : ");
		    int salary = sc.nextInt();

		    String sqlQuery = "UPDATE employee SET esal=" + salary + " WHERE eno=" + employeenumber;

		    int noOfRowsAffected = statement.executeUpdate(sqlQuery);
		    if(noOfRowsAffected != 0)
			{
				System.out.println("Employee data successfully updated. ");
			}
			else {
				System.out.println("Employee data not updated. ");
			}
			System.out.println(sqlQuery);

			
		} catch(ClassNotFoundException cnfEx)
		{
			cnfEx.printStackTrace();
		} catch(SQLException sqlEx)
		{
			sqlEx.printStackTrace();
		} finally {
			try {
				if(statement != null)
				{
					statement.close();

				}
				if(dbConn != null)
				{
					dbConn.close();

				}
			} catch(SQLException sqlEx)
			{
				sqlEx.printStackTrace();
			}
		}
	}

}


