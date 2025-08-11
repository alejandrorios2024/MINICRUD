import com.sun.source.tree.WhileLoopTree;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;


public class Main {
    public static void main(String[] args) {
        String Wallet = "C://Users//PC//IdeaProjects//Ayer//src//Wallet";
        System.setProperty("oracle.net.tns_admin", Wallet);
        String jdbcURL = "jdbc:oracle:thin:@localhost:1521:xe = " + Wallet;

        String Username = "ADMIN";
        String Password = "ALEJANDRO2006ac$";

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(jdbcURL, Username, Password);
            Statement stmt = con.createStatement();
            System.out.println("Connected to database");

            ResultSet rs = stmt.executeQuery("SELECT * FROM USUARIOS");

            while (rs.next()) {
                System.out.println("Wallet" + rs.getString(1));
            }
             rs.close();
            stmt.close();
            con.close();

        }catch (Exception e) {
            System.out.println("Error: " + e);
            e.printStackTrace();

        }




    }
}