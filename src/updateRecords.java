import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class updateRecords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
        try
        {
        	Class.forName("oracle.jdbc.driver.OracleDriver");
    		
    		Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","hr","pass");
    		
    		Statement stmt = con.createStatement();
    		int result = stmt.executeUpdate("update student set blood_grp='A+' where rollno=3");
    		System.out.println(result+" Record Updated Successfully");
        	
        }catch(Exception e)
        {
        	System.out.println(e);
        }

	}

}
