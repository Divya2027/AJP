import java.sql.*;
public class savepoint {
    public static void main(String[] args) {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:XE","System","12345"
            );

            System.out.println("connected");
            con.setAutoCommit(false);
            Statement st = con.createStatement();
            
            st.executeUpdate("insert into student3 values(222,'tiya')");
            Savepoint sp = con.setSavepoint("SP1");
            
            st.executeUpdate("insert into student3 values(333,'kiya')");
            con.rollback(sp);
            con.commit();
            
            
		}catch(Exception e) {
			e.printStackTrace();
		}
    }
}
