package myJDBCPractice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DemoJDBCUpdate {


	public static void main(String[] args) throws Exception {

		String url = "jdbc:postgresql://localhost:5432/demo";
		String uname = "postgres";
		String pass = "1234";
		String sql = "update student set sname = 'max' where sname ='john'";
		
		//Load Driver
		//Optional
		//Class.forName("org.postgresql.Driver");
		
		//Create Connection
		Connection con = DriverManager.getConnection(url,uname,pass);
		System.out.println("Connction Established");
		
		//Create Statement
		Statement st = con.createStatement();
		//Execute Statement
		st.execute(sql);
		
		
		//Close Connection
		con.close();
		System.out.println("Connction Closed");
		
		
	}

}
