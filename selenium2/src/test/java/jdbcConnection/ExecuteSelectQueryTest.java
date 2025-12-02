package jdbcConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class ExecuteSelectQueryTest {

	
	public static void main(String[] args) throws SQLException {
		Connection conn=null;
		 //step 1: load/register the database driver
		Driver driverref=new Driver();
		DriverManager.registerDriver(driverref);
		try {
    //step 2:connect to database
		    conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm", "root","root");
		System.out.println("============Done============");
	//step 3:create sql statement
		Statement stat = conn.createStatement();
	//step 4:execute select query and get result
		ResultSet resultset = stat.executeQuery("select * from project");
		while (resultset.next()) {
			System.out.println(resultset.getString(1) + "\t" + resultset.getString(2) + "\t" + resultset.getString(3) + "\t"+resultset.getString(4)+"\t"+resultset.getString(5)+"\t"+resultset.getInt(6));
		}


		}catch (Exception e) {
		System.out.println("handle exception");
	}finally {
		//step 5:close the connection
		conn.close();
		System.out.println("===============close the connection============");
      }
	}
}
