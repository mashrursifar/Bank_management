package Bank;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

public class Loan extends JFrame implements ActionListener {

    JButton withdrawButton, cancelButton;
    String pass;

    JTextField tf, phone;
    JPasswordField cF;
    JComboBox method;

    Loan(String pass) {
        this.pass = pass;


        setLayout(null);
        setTitle("Applying for loan");
        setSize(800,500);
        setLocation(450,60);
        getContentPane().setBackground(Color.WHITE);

        JLabel deposit = new JLabel("Enter Amount: ");
        deposit.setFont(new Font("Serif", Font.BOLD, 22));
        deposit.setBounds(30,100,250,30);
        add(deposit);

        tf = new JTextField();
        tf.setFont(new Font("Serif", Font.BOLD, 22));
        tf.setBounds(300,100,400,30);
        add(tf);



        JLabel accNo = new JLabel("Enter your pin: ");
        accNo.setFont(new Font("Serif", Font.BOLD, 22));
        accNo.setBounds(30,150,400,30);
        add(accNo);

        cF = new JPasswordField();
        cF.setFont(new Font("Serif", Font.BOLD, 22));
        cF.setBounds(300, 150, 400, 30);
        add(cF);



        JLabel selectMedium = new JLabel("Select loan type: ");
        selectMedium.setFont(new Font("Serif", Font.BOLD, 22));
        selectMedium.setBounds(30,200,250,30);
        add(selectMedium);

        String [] meth = {"","Home loan","Personal loan","Educational loan","Business loan"};
        method = new JComboBox(meth);
        method.setFont(new Font("Serif", Font.BOLD, 22));
        method.setBounds(300,200,400,30);

        add(method);

        withdrawButton = new JButton("Apply");
        withdrawButton.setFont(new Font("Serif", Font.BOLD, 22));
        withdrawButton.setBounds(450,270,200,30);
        withdrawButton.addActionListener(this);
        add(withdrawButton);

        cancelButton = new JButton("Back");
        cancelButton.setFont(new Font("Serif", Font.BOLD, 22));
        cancelButton.setBounds(450,320,200,30);
        cancelButton.addActionListener(this);
        add(cancelButton);

        setUndecorated(true);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae){

        String methodName = (String)method.getSelectedItem();
        String accNo = cF.getText();
        String amount = tf.getText();
        String type = "Deposit";
        String pin = pass;


        if(ae.getSource() == cancelButton){

            setVisible(false);
            new SignIn(pass).setVisible(true);

        }else {

            if (pass.equals(accNo)) {

                if (ae.getSource() == withdrawButton) {
                    if (methodName.equals("Home loan") || methodName.equals("Educational loan") || methodName.equals("Personal loan") || methodName.equals("Business loan")) {
                        try {
                            Date date = new Date();

                            Connect c = new Connect();
                            String query = "insert into transaction values('" + pin + "', '" + date + "', '" + type + "', '" + amount + "')";
                            c.st.executeUpdate(query);

                            JOptionPane.showMessageDialog(null, "Taka " + amount + " Loan approved\n Thanks for using our services");


                        } catch (Exception e) {
                            System.out.println(e);
                        }

                        new SignIn(pass).setVisible(true);

                        setVisible(false);
                    } else {
                        JOptionPane.showMessageDialog(null, "Select your operator");

                    }
                }

            } else {
                JOptionPane.showMessageDialog(null, "Incorrect Pin");
            }
        }

    }

}
