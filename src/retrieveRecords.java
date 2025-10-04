import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.Reader;
import java.sql.Blob;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class retrieveRecords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try
		{
			
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","hr","pass");
			
			Statement stmt = con.createStatement(); 
					
			ResultSet rs = stmt.executeQuery("select * from student");
			
			System.out.println("rollno\tname\tage\tgender\tdate_of_birth\tphone_no\temail\tblood_grp\t\t\taddress\tbranch\t\tclgname");
			
			while(rs.next())
			{
				
				int rollno = rs.getInt(1);
                String name = rs.getString(2);
                
				Blob b=rs.getBlob(12);
				byte barr[]=b.getBytes(1,(int)b.length());  
				              
				FileOutputStream fout = new FileOutputStream("D:\\Photo\\profpic_" + rollno + "_" + name + ".jpg"); 
				fout.write(barr);  
				              
				fout.close();
				
				Clob c = rs.getClob(13);
				Reader r = c.getCharacterStream();
				
				FileWriter fw = new FileWriter("D:\\dataFile_" + rollno + "_" + name + ".txt");
				
				
			    int i;
			    while((i=r.read())!=-1)
			    	fw.write((char)i);
			    
			    
			    fw.close();
				
				
				
			    System.out.println(rs.getInt(1) + "\t" + rs.getString(2) + "\t" + rs.getInt(3) + "\t" + 
	                       rs.getString(4) + "\t" + rs.getDate(5) + "\t" + rs.getLong(6) + "\t" + 
	                       rs.getString(7) + "\t" + rs.getString(8) + "\t" + rs.getString(9) + "\t" + 
	                       rs.getString(10) + "\t\t" + rs.getString(11));
			}	
			
			
		}catch(Exception e)
		{
			System.out.println(e);
		}

	}

}
/*rollno number(10),
name varchar2(50),
age number(3),
gender varchar2(10),
date_of_birth date,
phone_no number(12),
email varchar2(100),
blood_grp varchar2(5),
address varchar2(50),
branch varchar2(50),
clgname varchar2(50),
profpic BLOB,
resumee CLOB 
though not workig */