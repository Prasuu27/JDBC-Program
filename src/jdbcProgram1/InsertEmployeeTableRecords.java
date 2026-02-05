package jdbcProgram1;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;
public class InsertEmployeeTableRecords {
	static final String jdbcurl="jdbc:mysql://localhost:3306/coding";
	static final String username="root";
	static final String password="Pr@sanna27";
	public static void main(String args[]) {
		
	 try(Connection connection=
			  DriverManager.getConnection(jdbcurl,username, password);
		      Statement statement=connection.createStatement() ){
		 
		 String sqlQuery="insert into employee(eno,ename,esal,eaddr)"
				+ "values(111,'malli',60000.00,'hyd')";
		 int rowsAffected=statement.executeUpdate(sqlQuery);
		 
		 if(rowsAffected==1) {
			 System.out.println("Record inserted successfully");
			 
		 }else {
			 System.out.println("Record insertion failure");
		 }
	      } catch(SQLException e) {
	    	  e.printStackTrace();
	      }
	  }
}
