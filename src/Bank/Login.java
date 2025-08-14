package Bank;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {

    JButton signIN, clear,register;
    JPasswordField passwordText;
    JTextField logText;
    Login(){
        setLayout(null);

        setTitle("NextGen Bank");
        setSize(1000,900);

        setLocation(400,30);
        getContentPane().setBackground(Color.white);


        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Icon/NextGen.png"));
        Image i2 = i1.getImage().getScaledInstance(300,300,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);

        JLabel label = new JLabel(i3);
        label.setBounds(380,10,300,300);
        add(label);

        JLabel text = new JLabel("Welcome to NextGen Banking");
        text.setFont(new Font("Autos", Font.BOLD, 38));
        text.setBounds(220,300,600,50);
        add(text);

        JLabel login = new JLabel("Login:");
        login.setFont(new Font("Autos", Font.BOLD, 25));
        login.setBounds(220, 400,150,30);
        add(login);

        logText = new JTextField();
        logText.setFont(new Font("Autos", Font.PLAIN, 16));
        logText.setBounds(370, 400,400,30);
        add(logText);

        JLabel password = new JLabel("Password:");
        password.setFont(new Font("Autos", Font.BOLD, 25));
        password.setBounds(220, 450,150,30);
        add(password);

        passwordText = new JPasswordField();
        passwordText.setFont(new Font("Autos", Font.PLAIN, 16));
        passwordText.setBounds(370,450,400,30);
        add(passwordText);

        signIN = new JButton("Login");
        signIN.setFont(new Font("Autos", Font.BOLD, 25));
        signIN.setBackground(Color.BLACK);
        signIN.setForeground(Color.WHITE);
        signIN.setBounds(400, 500,150,40);
        signIN.addActionListener(this);
        add(signIN);

        clear = new JButton("Clear");
        clear.setFont(new Font("Autos", Font.BOLD, 25));
        clear.setBackground(Color.BLACK);
        clear.setForeground(Color.WHITE);
        clear.setBounds(600, 500,150,40);
        clear.addActionListener(this);
        add(clear);

        register = new JButton("Registration");
        register.setFont(new Font("Autos", Font.BOLD, 25));
        register.setBackground(Color.BLACK);
        register.setForeground(Color.WHITE);
        register.setBounds(400, 570,350,40);
        register.addActionListener(this);
        add(register);

        setVisible(true);
    }
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == signIN){

            String cardNumber = logText.getText();
            String pin = passwordText.getText();

            String query;
            Connect c = new Connect();
            query = "select * from log where cardnumber='"+cardNumber+"' and pin='"+pin+"'" ;

            try {

                ResultSet res = c.st.executeQuery(query);
                if(res.next()){
                    setVisible(false);
                    new SignIn(pin);
                }else {
                    JOptionPane.showMessageDialog(null, "Invalid Card Number or Pin");
                }

            } catch (Exception ex) {
                System.out.println(ex);
            }

        }else if(e.getSource() == clear){
            passwordText.setText("");
            logText.setText("");
        }else if(e.getSource() == register){

            new Registration("");
            setVisible(false);
        }
    }
    public static void main(String[] args) {
        new Login();


    }


}