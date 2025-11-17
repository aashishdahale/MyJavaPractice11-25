package myJDBCPractice;
import java.sql.*;

public class DemoJDBC {

	public static void main(String[] args) throws Exception {

		String url = "jdbc:postgresql://localhost:5432/demo";
		String uname = "postgres";
		String pass = "1234";
		String sql = "select sname from student where sid = 1";
		
		//Load Driver
		//Optional
		//Class.forName("org.postgresql.Driver");
		
		//Create Connection
		Connection con = DriverManager.getConnection(url,uname,pass);
		System.out.println("Connction Established");
		
		//Create Statement
		Statement st = con.createStatement();
		//Execute Statement //Store Response store
		ResultSet rs = st.executeQuery(sql);
		//put pointer before
		rs.next();
		String name = rs.getString("sname");
		System.out.println("Your name is "+name);
		//Close Connection
		con.close();
		System.out.println("Connction Closed");
		
		
	}

}
