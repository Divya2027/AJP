package UNIT_4.DB_project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.Scanner;

public class blobfiles {
    public static void main(String[] args) {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:XE","System","12345"
            );

            System.out.println("connected");

            Statement st = con.createStatement();

            // Drop table if exists
//           try {
//                st.executeUpdate("DROP TABLE Student3");
//            } catch(Exception e) {}

//            // Create table
//            st.executeUpdate("CREATE TABLE Student3 (id NUMBER PRIMARY KEY, name VARCHAR2(20))");
//            System.out.println("table created ");
//            
//            // Insert data
//            st.executeUpdate("INSERT INTO Student3 VALUES (1, 'mahi')");
//            st.executeUpdate("INSERT INTO Student3 VALUES (2, 'piya')");
//            st.executeUpdate("INSERT INTO Student3 VALUES (3, 'payal')");
//            st.executeUpdate("INSERT INTO Student3 VALUES (4, 'payal')");
//            System.out.println("data inserted");
            
            
            // for user input
            Scanner s = new Scanner(System.in);
            System.out.println("enter name for id = 2");
            String nm = s.nextLine();
            
            
           
           String query = "update student3 set name =' " +nm+ "' where id = 2";
           st.executeUpdate(query);
           System.out.println("update data");
           
//           String query ="delete from student3 where id=3";
//           int n =st.executeUpdate(query);
//           System.out.println(n + "  rows affected");
            
            
            // select query
            String query1 ="select * from student3";
            ResultSet rs =  st.executeQuery(query1);
            while(rs.next()) {
//            	int id = rs.getInt("id");
//            	String name = rs.getString("name");
//            	System.out.println(id+" "+name);
            	
            	System.out.println(rs.getInt("id")+" "+rs.getString("name"));
            	
            }

            
            con.close();
            st.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
