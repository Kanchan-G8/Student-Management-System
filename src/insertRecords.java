
 
 import java.io.File;
 
import java.io.FileInputStream;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class insertRecords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		try
		{
			
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","hr","pass");
			
			PreparedStatement ps = con.prepareStatement("insert into student values(?,?,?,?,?,?,?,?,?,?,?,?,?)");
			
			ps.setInt(1,1);
			ps.setString(2,"Kanchan");
			ps.setInt(3,22);
			ps.setString(4,"female");
			ps.setDate(5, java.sql.Date.valueOf("2003-04-08"));
			ps.setInt(6,98);
			ps.setString(7,"kanchan@gmail.com");
			ps.setString(8,"o+");
			ps.setString(9,"Shikrapur-Pune");
			ps.setString(10,"Computer");
			ps.setString(11,"Alard College");
			
			FileInputStream fin=new FileInputStream("D:\\prof.jpg");  
			ps.setBinaryStream(12,fin,fin.available());  
			
			File f = new File("D:\\Gaikwad-Kanchan CV.docx");
            FileReader fr = new FileReader(f);
			ps.setCharacterStream(13,fr,(int)f.length());
			
			int r1= ps.executeUpdate();
			
			ps.setInt(1,2);
			ps.setString(2,"Sakshi");
			ps.setInt(3,19);
			ps.setString(4,"female");
			ps.setDate(5, java.sql.Date.valueOf("2005-09-28"));
			ps.setInt(6,76);
			ps.setString(7,"sakshi@gmail.com");
			ps.setString(8,"b+");
			ps.setString(9,"Shikrapur-Pune");
			ps.setString(10,"BCS");
			ps.setString(11,"New Modern");
			
			FileInputStream fin2=new FileInputStream("D:\\prof.jpg");  
			ps.setBinaryStream(12,fin2,fin2.available());  
			
			File f2 = new File("D:\\Gaikwad-Kanchan CV.docx");
            FileReader fr2 = new FileReader(f);
			ps.setCharacterStream(13,fr2,(int)f2.length());
			
			int r2= ps.executeUpdate();
			
			ps.setInt(1,3);
			ps.setString(2,"Tanmay");
			ps.setInt(3,18);
			ps.setString(4,"male");
			ps.setDate(5, java.sql.Date.valueOf("2008-05-19"));
			ps.setInt(6,65);
			ps.setString(7,"Tanmay@gmail.com");
			ps.setString(8,"a+");
			ps.setString(9,"Shikrapur-Pune");
			ps.setString(10,"Mechanical");
			ps.setString(11,"SBD Vidyalay");
			
			FileInputStream fin3=new FileInputStream("D:\\prof.jpg");  
			ps.setBinaryStream(12,fin3,fin3.available());  
			
			File f3 = new File("D:\\Gaikwad-Kanchan CV.docx");
            FileReader fr3 = new FileReader(f);
			ps.setCharacterStream(13,fr3,(int)f3.length());
			
			int r3= ps.executeUpdate();
			System.out.println((r1+r2+r3) + " Records Inserted Successfully!");

			fin.close();
            fr.close();
            ps.close();
			con.close();
			
		}catch(Exception e)
		{
			System.out.println(e);
		}

	}

}

