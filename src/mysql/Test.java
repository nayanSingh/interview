package mysql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Test {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		Class.forName("com.mysql.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/test", "root", "root");

		Statement st = con.createStatement();
		ResultSet r = st.executeQuery("select * from emp");
		while (r.next()) {
			System.out.print(r.getInt(1) + "|" + r.getString(2)+"\n");

		}
	}
}