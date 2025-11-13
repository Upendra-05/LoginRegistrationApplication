package mypackage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO 
{
	public static final String URL = "jdbc:oracle:thin:@localhost:1521:XE";
	public static final String USER = "system";
	public static final String PASS = "1405";
	
	static {
		try 
		{
			Class.forName("oracle.jdbc.driver.OracleDriver");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static boolean registerUser(String username, String password)
	{
		String sql = "insert into accounts(username,password) values(?,?)";
		try(Connection con = DriverManager.getConnection(URL,USER,PASS);
			PreparedStatement stmt = con.prepareStatement(sql))
		{
			stmt.setString(1,username);
			stmt.setString(2,password);
			
			int rows = stmt.executeUpdate();
			return rows > 0 ;
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return false;
	}
	public static boolean validateUser(String username, String password)
	{
		String sql = "select * from accounts where username=? and password=?";
		try(Connection con = DriverManager.getConnection(URL,USER,PASS);
			PreparedStatement ps = con.prepareStatement(sql))
		{
			ps.setString(1,username);
			ps.setString(2,password);
			
			ResultSet rs = ps.executeQuery();
			return rs.next();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return false;
	}
}
