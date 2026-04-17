import java.sql.*;

public class scrolls {
    public static void main(String[] args) {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:XE","System","12345"
            );
            System.out.println("connected");
            
            Statement st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet rs = st.executeQuery("select * from student3");
            
//            while(rs.next()) {
//            	System.out.println(rs.getInt("id") + " " + rs.getString("name"));
//            }
//            
            System.out.println("---------backward----------------");
            // isme hame pehle next() chalayege fir previous() chalayege agr hame seedha previous chalana h toh rs.afterLast() use karke previous chala sakte h
            rs.afterLast();
            while(rs.previous()) {
            	System.out.println(rs.getInt("id") + " " + rs.getString("name"));
            }
            // specific row ke liye
            rs.absolute(4);
            System.out.println("id at 4th row = "+rs.getInt("id"));
            System.out.println("name at 4th row = "+rs.getString("name"));
            
            
            System.out.println("---------forward----------------");
            rs.beforeFirst();
            while(rs.next()) {
            	System.out.println(rs.getInt("id") + " " + rs.getString("name"));
            }
            
		 } catch(Exception e) {
	            e.printStackTrace();
	        }
    }
}
