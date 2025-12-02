package jdbcConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class ExecuteNonSelectQueryTest {

	public static void main(String[] args) throws SQLException {
		 //step 1: load/register the database driver
		Driver driverref=new Driver();
		DriverManager.registerDriver(driverref);
    //step 2:connect to database
		Connection conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm", "root","root");
		System.out.println("============Done============");
	//step 3:create sql statement
		Statement stat = conn.createStatement();
	//step 4:execute non- select query and get result
		int result = stat.executeUpdate(" insert into project values( 'TY_PROJ_1995','Shruthi','08/24/2020','FB_50','On Going','118');");
		System.out.println(result);
	//step 5:close the connection
		conn.close();

	}

}
