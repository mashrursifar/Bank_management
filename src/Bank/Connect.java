package Bank;
import java.sql.*;

public class Connect {

    Connection con;
    Statement st;

    Connect(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql:///bank_server","root","1234");
            st = con.createStatement();

        }catch (Exception e){
            System.out.println(e);
        }
    }
}
