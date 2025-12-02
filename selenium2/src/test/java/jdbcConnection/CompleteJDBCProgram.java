package jdbcConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class CompleteJDBCProgram {

	public static void main(String[] args) throws SQLException {
		//Create a database
		Driver driver=new Driver();
		DriverManager.registerDriver(driver);
		
		
		Connection conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/","root","root");
		Statement stat = conn.createStatement();
		
		stat.executeUpdate("CREATE DATABASE IF NOT EXISTS Schooldb");
		System.out.println("Database created successfully");
		
		//Connect to new database
		conn=DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/Schooldb","root","root");
		stat = conn.createStatement();
		
	     stat.executeUpdate("TRUNCATE TABLE student");
	     System.out.println("Old records cleared successfully");

		
		//Create a table
		stat.executeUpdate("CREATE TABLE IF NOT EXISTS Student(id INT Auto_INCREMENT PRIMARY KEY, name VARCHAR(50),marks INT)");
		System.out.println("Table created successfully");
		
		
		
		//Insert values
		stat.executeUpdate("INSERT INTO Student(name,marks) VALUES('Jyothi',85)");
		stat.executeUpdate("INSERT INTO Student(name,marks) VALUES('Shruthi',80)");
		stat.executeUpdate("INSERT INTO Student(name,marks) VALUES('Ananya',95)");
		stat.executeUpdate("INSERT INTO Student(name,marks) VALUES('Swathi',70)");
		System.out.println("Data inserted successfully");

		//Display the values
		System.out.println("\n Student table data:");
		ResultSet resultSet = stat.executeQuery("SELECT * FROM Student");
		while(resultSet.next()){
			System.out.println(resultSet.getInt("id")+ " | " + resultSet.getString("name")+ " | " + resultSet.getInt("marks"));	
		}	
		//Update data
			stat.executeUpdate("UPDATE Student SET marks=98 WHERE name='Ananya'");
			System.out.println("\n Record updated successfully");
			
		//Display the updated values
			System.out.println("\n Updated values");
			ResultSet resultSet1 = stat.executeQuery("SELECT * FROM Student");
			while(resultSet1.next()) {
				System.out.println(resultSet1.getInt("id") + "|"+resultSet1.getString("name") + "|"+resultSet1.getInt("marks"));
			}
			//close the connection
				conn.close();
				System.out.println("\nConnection closed");
	 }
		
	}


