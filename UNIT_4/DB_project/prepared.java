
import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class prepared {
    public static void main(String[] args) {
        try {
			Class.forName("oracle.jdbc.driver.OracleDriver");

            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:XE","System","12345"
            );

            System.out.println("connected");
            
//            // data insert for Prepared Statement
//            String query = "insert into Student3 values(?,?)";
//            PreparedStatement pst = con.prepareStatement(query);
//            pst.setInt(1, 7);
//            pst.setString(2, "niya");
//            pst.executeUpdate();
            
           
//            pst.setInt(1, 6);
//            pst.setString(2, "hina");
//            pst.executeUpdate();
//            System.out.println("data insert");
            
            
            Scanner s = new Scanner(System.in);
            System.out.println("enter name:");
            String n = s.nextLine();
            
             //update 
          String query = "update Student3 set name=? where id =?";
          PreparedStatement pst = con.prepareStatement(query);
          pst.setString(1, n);
          pst.setInt(2, 4);
          pst.executeUpdate();
          System.out.println("update data");
            
//            // delete query 
////            String query = "delete Student3 where id =?";
//            String query = "delete Student3 where name =?";
//            PreparedStatement pst = con.prepareStatement(query);
////            pst.setInt(1, 2);
//            pst.setString(1, "hina");
//            pst.executeUpdate();
//            System.out.println("delete data");
            
            
//            //select query
//            String query1 = "select * from Student3";
//            PreparedStatement pst1 = con.prepareStatement(query1);
//            ResultSet rs = pst1.executeQuery();
//            while(rs.next()) {
//            	System.out.println(rs.getInt("id")+" "+ rs.getString("name"));
//            }
            
            
            
            
		}catch(Exception e) {
			e.printStackTrace();
		}
    }
}
