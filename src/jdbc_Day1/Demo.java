package jdbc_Day1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
public class Demo {
	
	public static void main(String[] args) {
		String url ="jdbc:mysql://127.0.0.1:3306/task_managment_system";
		String userName="root";
		String Password="400074";
		
	try {
		Connection connection= DriverManager.getConnection(url,userName,Password);
		System.out.println("Database connected Successfully");
		Statement statement = connection.createStatement();

		String sql = "insert into course(courseID, courseTitle, credits) values\r\n"
		        + "('C7','History','20');";

		int result = statement.executeUpdate(sql);

		if (result == 1) {
		    System.out.println("Record inserted successfully");
		}
		connection.close();
		
	} catch (SQLException e) {
		System.out.println("Database Connection failed");
		e.printStackTrace();
		
	}	
	}

}



// URL , UerName, Password