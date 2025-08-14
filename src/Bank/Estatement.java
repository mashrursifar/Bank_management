package Bank;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class Estatement extends JFrame implements ActionListener {

    JButton b1;
    JLabel l3, l4;
    JTextArea transactionArea;
    String pass;
    Estatement(String pass) {

        this.pass = pass;

        setTitle("E Statement");
        getContentPane().setBackground(Color.WHITE);
        setSize(500, 800);
        setLocation(600, 50);

        setLayout(null);

        JLabel l2 = new JLabel("NextGen Bank");
        l2.setFont(new Font("Times New Roman", Font.BOLD, 28));
        l2.setBounds(150, 20, 300, 40);
        add(l2);

        l3 = new JLabel();
        l3.setBounds(20, 80, 400, 20);
        add(l3);

        l4 = new JLabel();
        l4.setBounds(20, 680, 400, 20);
        add(l4);


        transactionArea = new JTextArea();
        transactionArea.setFont(new Font("Aptos Narrow", Font.PLAIN, 12));
        transactionArea.setEditable(false);
        transactionArea.setLineWrap(true);
        transactionArea.setWrapStyleWord(true);


        JScrollPane scrollPane = new JScrollPane(transactionArea);
        scrollPane.setBounds(20, 120, 450, 550);
        add(scrollPane);

        try {
            Connect c = new Connect();
            ResultSet rs = c.st.executeQuery("select * from log where pin = '" + pass + "'");
            if (rs.next()) {
                l3.setText("Card Number: " + rs.getString("cardnumber").substring(0, 4) + "XXXXXXXX" + rs.getString("cardnumber").substring(12));
            }
        } catch (Exception e) {
            System.out.println(e);
        }

        try {
            int balance = 0;
            StringBuilder transactions = new StringBuilder();
            Connect c1 = new Connect();
            ResultSet rs = c1.st.executeQuery("SELECT * FROM transaction where pin = '" + pass + "'");
            while (rs.next()) {
                transactions.append(rs.getString("date"))
                        .append("    ")
                        .append(rs.getString("type"))
                        .append("  ")
                        .append(rs.getString("amount"))
                        .append(" TK ")
                        .append("\n");
                if (rs.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(rs.getString("amount"));
                } else {
                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            }
            transactionArea.setText(transactions.toString());
            l4.setText("Your total Balance is TK " + balance);
        } catch (Exception e) {
            System.out.println(e);
        }

        b1 = new JButton("Back");
        b1.setBounds(20, 720, 100, 25);
        b1.addActionListener(this);
        add(b1);

        setUndecorated(true);
    }

    public void actionPerformed(ActionEvent ae) {
        this.setVisible(false);
        new SignIn(pass);
    }

}
