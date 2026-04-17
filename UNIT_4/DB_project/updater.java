import java.sql.*;

public class updater {
    public static void main(String[] args) {
        try {
			Class.forName("oracle.jdbc.driver.OracleDriver");

            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:XE","System","12345"
            );

            System.out.println("connected");
            
            Statement st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ResultSet rs = st.executeQuery("select id, name from student3");
          //insert
            
//            rs.absolute(3);
//            rs.updateInt("id",10);
//            rs.updateString("name","diva");
//            rs.updateRow();
            
            
//            rs.moveToInsertRow();
//            rs.updateInt("id", 3);
//            rs.updateString("name", "miya");
//            rs.insertRow();
            
            //delete
//            rs.absolute(2);
//            rs.deleteRow();
            
            while(rs.next()) {
            	int r = rs.getInt("id");
            	if(r == 2) {
            		rs.updateString("name", "hello");
            		rs.updateRow();
            	}
            }
            
            
            
		} catch(Exception e) {
            e.printStackTrace();
        }
    }
}
