package myJDBCPractice;
import java.sql.*;


public class DemoJDBCGetAll {

	public static void main(String[] args) throws Exception {

		String url = "jdbc:postgresql://localhost:5432/demo";
		String uname = "postgres";
		String pass = "1234";
		String sql = "select * from student";
		
		//Load Driver
		//Optional
		//Class.forName("org.postgresql.Driver");
		
		//Create Connection
		Connection con = DriverManager.getConnection(url,uname,pass);
		System.out.println("Connction Established");
		
		//Create Statement
		Statement st = con.createStatement();
		
		//Store Response store //Execute Statement 
		ResultSet rs = st.executeQuery(sql);

		//Find All Columns
		while(rs.next()) {
			System.out.println(rs.getInt("sid")+" - "
					+rs.getString("sname") + " - "
					+rs.getInt("marks"));
		}
		
		//Close Connection
		con.close();
		System.out.println("Connction Closed");
		
		
	}

}
