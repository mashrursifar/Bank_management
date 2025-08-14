package Bank;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

public class ChangePin extends JFrame implements ActionListener {

    JButton withdrawButton, cancelButton;
    String pass;

    JPasswordField cPin, nPin,rPin;


    ChangePin(String pass) {
        this.pass = pass;


        setLayout(null);
        setTitle("Mobile Recharge");
        setSize(800,500);
        setLocation(450,60);
        getContentPane().setBackground(Color.WHITE);

        JLabel deposit = new JLabel("Current Pin: ");
        deposit.setFont(new Font("Serif", Font.BOLD, 22));
        deposit.setBounds(30,50,250,30);
        add(deposit);

        cPin = new JPasswordField();
        cPin.setFont(new Font("Serif", Font.BOLD, 22));
        cPin.setBounds(300,50,400,30);
        add(cPin);

        JLabel number = new JLabel("Enter new Pin: ");
        number.setFont(new Font("Serif", Font.BOLD, 22));
        number.setBounds(30,100,250,30);
        add(number);

        nPin = new JPasswordField();
        nPin.setFont(new Font("Serif", Font.BOLD, 22));
        nPin.setBounds(300,100,400,30);
        add(nPin);


        JLabel accNo = new JLabel("Re-enter new Pin: ");
        accNo.setFont(new Font("Serif", Font.BOLD, 22));
        accNo.setBounds(30,150,400,30);
        add(accNo);

        rPin = new JPasswordField();
        rPin.setFont(new Font("Serif", Font.BOLD, 22));
        rPin.setBounds(300, 150, 400, 30);
        add(rPin);




        withdrawButton = new JButton("Change");
        withdrawButton.setFont(new Font("Serif", Font.BOLD, 22));
        withdrawButton.setBounds(450,220,200,30);
        withdrawButton.addActionListener(this);
        add(withdrawButton);

        cancelButton = new JButton("Back");
        cancelButton.setFont(new Font("Serif", Font.BOLD, 22));
        cancelButton.setBounds(450,270,200,30);
        cancelButton.addActionListener(this);
        add(cancelButton);

        setUndecorated(true);
        setVisible(true);
    }

    private JPasswordField getNPin() {
        return nPin;
    }

    public void actionPerformed(ActionEvent ae){

        String currentPin = cPin.getText();
        String newPin = nPin.getText();
        String rePin = rPin.getText();

            if(ae.getSource() == withdrawButton){
                try{
                    if(!pass.equals(currentPin)){
                        JOptionPane.showMessageDialog(null, "Incorrect Pin");
                    }else {
                        if(newPin.equals("")){
                            JOptionPane.showMessageDialog(null, "Enter New Pin");
                        } else if (rePin.equals("")) {
                            JOptionPane.showMessageDialog(null, "Enter Re-enter New Pin");
                        }else if(newPin.equals(rePin)){

                            Connect c = new Connect();
                            String query1 = "update transaction set pin = '"+rePin+"' where pin = '"+pass+"'";
                            String query2 = "update account_details set pin = '"+rePin+"' where pin = '"+pass+"'";
                            String query3 = "update log set pin = '"+rePin+"' where pin = '"+pass+"'";

                            c.st.executeUpdate(query1);
                            c.st.executeUpdate(query2);
                            c.st.executeUpdate(query3);

                            JOptionPane.showMessageDialog(null, "Pin Changed Successfully");
                            setVisible(false);
                            new Login();
                        }else {
                            JOptionPane.showMessageDialog(null, "New Pin and confirmation Pin doesn't match");
                        }

                    }
                }catch(Exception e){
                    System.out.println(e);
                }



            }else if (ae.getSource() == cancelButton) {

             setVisible(false);
             new SignIn(pass);
        }

    }



}
