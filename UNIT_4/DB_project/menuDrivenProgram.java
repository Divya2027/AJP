
import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class menuDrivenProgram {
    public static void main(String[] args) {
        try {
			Class.forName("oracle.jdbc.driver.OracleDriver");

            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:XE","System","12345"
            );
            System.out.println("connected");
            
//            Statement st = con.createStatement();
//            st.executeUpdate("CREATE TABLE Student4 (id NUMBER PRIMARY KEY, name VARCHAR2(20))");
//            System.out.println("table created ");
            
            Scanner s = new Scanner(System.in);
            int n = 0;
            while(n!=5) {
            	 System.out.println("\n--- MENU ---");
                 System.out.println("1. Insert Data");
                 System.out.println("2. Update Data");
                 System.out.println("3. Delete Data");
                 System.out.println("4. Retrive Data");
                 System.out.println("5. Exit");
                 System.out.print("Enter choice: ");

                 n = s.nextInt();
            	switch(n) {
            	case 1: 
            		System.out.println("Insert Data");
                    System.out.print("Enter id: ");
                    int id = s.nextInt();
                    s.nextLine();
                    System.out.print("Enter name: ");
                    String name = s.nextLine();

                    String query1 = "INSERT INTO Student4 VALUES (?, ?)";
                    PreparedStatement pst1 = con.prepareStatement(query1);
                    pst1.setInt(1, id);
                    pst1.setString(2, name);
                    pst1.executeUpdate();

                    System.out.println("Data inserted");
                    break;
                    
            	case 2:
            		System.out.println("Update Data");
                    System.out.print("Enter id: ");
                    id = s.nextInt();
                    s.nextLine();
                    System.out.print("Enter new name: ");
                    name = s.nextLine();

                    String query2 = "UPDATE Student4 SET name=? WHERE id=?";
                    PreparedStatement pst2 = con.prepareStatement(query2);
                    pst2.setString(1, name);
                    pst2.setInt(2, id);
                    pst2.executeUpdate();

                    System.out.println("Data updated");
                    break;
                    
            	case 3:
            		System.out.println("Delete Data");
                    System.out.print("Enter id: ");
                    id = s.nextInt();

                    String query3 = "DELETE FROM Student4 WHERE id=?";
                    PreparedStatement pst3 = con.prepareStatement(query3);
                    pst3.setInt(1, id);
                    pst3.executeUpdate();

                    System.out.println("Data deleted");
                    break;
                    
            	case 4:
                    System.out.println("Retrieve Data");

                    String query4 = "SELECT * FROM Student4";
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery(query4);

                    while (rs.next()) {
                        System.out.println(
                            rs.getInt("id") + " - " + rs.getString("name")
                        );
                    }
                    break;
                    
            	case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            	}
            }
            
		}catch(Exception e) {
			e.printStackTrace();
		}
    }
}
