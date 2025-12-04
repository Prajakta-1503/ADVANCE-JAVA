import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;


public class TestCreateStatement {

	public static void main(String[] args) {
		Connection conn = null;
		
		try {
			DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
			String url = "jdbc:mysql://192.168.10.117:3306/dac51?useSSL=false";
			conn=DriverManager.getConnection(url,"dac51","welcome");
			if(conn!=null) {
				System.out.println("Connection Done");
			}else {
				System.out.println("Connection Not Done ");
			}
			Statement st = conn.createStatement();
			ResultSet rs = st.executeQuery("select * from myproduct");
			
			while(rs.next()) {
				System.out.println("pid"+rs.getInt(1));
				System.out.println("pname"+rs.getString(2));
				System.out.println("pid"+rs.getInt(3));
				System.out.println("pid"+rs.getDouble(4));
				System.out.println("pid"+rs.getDate(5));	
			}
			
			int pid = 2;
			String pname = "bbb";
			int qty = 43;
			double price = 564.7;
			LocalDate ldt =LocalDate.now();
			String sqlDate= ldt.toString();
			String query="insert into myproduct values("+pid+",'"+pname+"',"+qty+","+price+",'"+sqlDate+"')";
			System.out.println(query);
			int n = st.executeUpdate(query);
			if(n>0) {
				System.out.println("Insertion Done.");
			}else {
				System.out.println("Insertion Not Done.");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
			try {
				conn.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}

}
