package jdbcConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.mysql.cj.jdbc.Driver;

public class SampleUnitTestToCheckProjectInBackEnd {

	@Test
	public void projectCheckTest() throws SQLException {
		String expectedProjectName="FB_01";
		boolean flag=false;
		 //step 1: load/register the database driver
		Driver driverref=new Driver();
		DriverManager.registerDriver(driverref);
		//step 2expectedProjectName+"is available":connect to database
		Connection conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm", "root","root");
		System.out.println("============Done============");
		//step 3:create sql statement
		Statement stat = conn.createStatement();
		//step 4:execute select query and get result
		ResultSet resultset = stat.executeQuery("select * from project");
		while (resultset.next()) {
			String actProjectName = resultset.getString(4);
			if(expectedProjectName.equals(actProjectName)) {
				flag=true;
				System.out.println(expectedProjectName+ "is available==PASS");
			}
		}
		if(flag==false)
		{
			System.out.println(expectedProjectName+"is not available==FAIL");
			Assert.fail();
		}
		//step 5:close the connection
		conn.close();

	}
		
	}
		

	


