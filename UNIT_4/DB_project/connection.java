import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.*;

public class connection {
    public static void main(String[] args) {
        Connection con = null;
		try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

         con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:XE","System","12345"
            );

            System.out.println("connected");
            con.setAutoCommit(false);

            Statement st = con.createStatement();
            st.executeUpdate("insert into student3 values(20,'tiya')");
            con.commit();
            
            // con.rollback(); // after commit() rollback use nhi hota , rollback() commit() se pehle chal sakta h
            // mostly iska use excrption handling me use hota
            
		 } catch(Exception e) {
//	            e.printStackTrace();
			 try {
				 con.rollback(); 
			 }catch(SQLException e1) {
				 e1.printStackTrace();
			 }
	            
	        }
    }
}
