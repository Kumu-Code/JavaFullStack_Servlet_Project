package dao;
import java.sql.*;
import model.User;

public class UserDao {
	static {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		}
		catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
	public boolean register(User user) throws SQLException {
		String url="jdbc:mysql://localhost:3306/Kumudham";
		String dbUser="root";
		String dbPwd="MySqlKumu";
		try(Connection con=DriverManager.getConnection(url,dbUser,dbPwd)){
			PreparedStatement ps=con.prepareStatement("insert into User(email,password) values(?,?)");
			ps.setString(1, user.getEmail());
			ps.setString(2, user.getPassword());
			int result=ps.executeUpdate();
			return result>0;
		}
		catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public boolean validateLogin(String email,String password) throws SQLException {
		String url="jdbc:mysql://localhost:3306/Kumudham";
		String dbUser="root";
		String dbPwd="MySqlKumu";
		try(Connection con=DriverManager.getConnection(url,dbUser,dbPwd)){
			PreparedStatement ps=con.prepareStatement("Select * from User where email=? and password=?");
			ps.setString(1, email);
			ps.setString(2, password);
			ResultSet rs=ps.executeQuery();
			return rs.next();
		}
		catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}
}
