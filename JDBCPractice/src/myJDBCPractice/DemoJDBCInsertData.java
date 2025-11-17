package myJDBCPractice;

import java.sql.*;

public class DemoJDBCInsertData {

	public static void main(String[] args) throws Exception {

		String url = "jdbc:postgresql://localhost:5432/demo";
		String uname = "postgres";
		String pass = "1234";
		String sql = "insert into student values (5,'john', 90)";
		
		//Load Driver
		//Optional
		//Class.forName("org.postgresql.Driver");
		
		//Create Connection
		Connection con = DriverManager.getConnection(url,uname,pass);
		System.out.println("Connction Established");
		
		//Create Statement
		Statement st = con.createStatement();
		//Store Response boolean //Execute Statement
		
		boolean status = st.execute(sql);
		System.out.println(status);
		
		//Close Connection
		con.close();
		System.out.println("Connction Closed");
		
		
	}

}