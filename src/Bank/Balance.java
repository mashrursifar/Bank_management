package Bank;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Balance extends JFrame  {

    String pass;
    private int balance = 0;

    Balance(String pass){
            this.pass = pass;


        try {
            Connect c = new Connect();
            ResultSet rs = c.st.executeQuery("select * from transaction where pin = '" + pass + "'");


            while(rs.next()){

                if(rs.getString("type").equals("Deposit")){
                    balance += Integer.parseInt(rs.getString("amount"));
                }else if(rs.getString("type").equals("Withdraw")){
                    balance -= Integer.parseInt(rs.getString("amount"));
                }


            }

            JOptionPane.showMessageDialog(null, "Your Account's Current Balance is: " + balance+" Taka");
        }catch (Exception e) {
            System.out.println(e);
        }
    }

    int getBalance(){

        return balance;
    }


}
