import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.*;

public class addBatch {
    public static void main(String[] args) {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:XE","System","12345"
            );

            System.out.println("connected");
            Statement st = con.createStatement();
            
//            st.addBatch("insert into student3 VALUES (201, 'mahi')");
//            st.addBatch("insert into student3 values (202, 'priya')");
//            st.addBatch("insert into student3 values (203, 'kiva')");
//            st.addBatch("update student3 set name ='kiva' where id = 7");
//            st.addBatch("delete from student3 where id=202");
//            
//            st.executeBatch();
//            System.out.println("Batch executed successfully!");
            
            System.out.println(con.getAutoCommit()); // default autoCommit = true

            
	  } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
