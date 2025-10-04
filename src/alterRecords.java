import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class alterRecords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try
		{
			
            Class.forName("oracle.jdbc.driver.OracleDriver");
    		
    		Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","hr","pass");
    		
    		Statement stmt = con.createStatement();
    		/*
    		stmt.executeUpdate("alter table student add backlogs varchar2(10)");
    		System.out.println("Column added successfully!");
    		*/
    		
    		stmt.executeUpdate("alter table student drop column backlogs");
    		System.out.println("column (backlogs) deleted Successfully!");
			
			
		}catch(Exception e)
		{
			System.out.println(e);
		}

	}

}
