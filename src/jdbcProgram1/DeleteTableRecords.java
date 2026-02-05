package jdbcProgram1;


	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.SQLException;
	import java.sql.Statement;
	
	public class DeleteTableRecords {

		public static void main(String[] args) {
			
			Connection dbConn = null;
			Statement dbStmt = null;
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				dbConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/coding","root","Pr@sanna27");
				dbStmt = dbConn.createStatement();
				String sqlQuery1 = "DELETE FROM employee where eno = 101";
			    int noOfRowsAffected = dbStmt.executeUpdate(sqlQuery1);
			    if(noOfRowsAffected != 0)
			    {
			    	System.out.println("Record 1 successfully deleted.");
			    }
				
			} catch(ClassNotFoundException cnfEx)
			{
				cnfEx.printStackTrace();
			} catch(SQLException sqlEx)
			{
				sqlEx.printStackTrace();
			} finally {
				try {
					if(dbStmt != null)
					{
						dbStmt.close();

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


