package Bank;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Date;

public class Deposit extends JFrame implements ActionListener {

    JButton depositButton, cancelButton;
    String pass;
    
    JTextField tf, cF;
    JComboBox method;

    Deposit(String pass) {
        this.pass = pass;


        setLayout(null);
        setTitle("Deposit");
        setSize(800,500);
        setLocation(450,60);
        getContentPane().setBackground(Color.WHITE);

        JLabel deposit = new JLabel("Enter Deposit Amount: ");
        deposit.setFont(new Font("Serif", Font.BOLD, 22));
        deposit.setBounds(30,100,250,30);
        add(deposit);

        tf = new JTextField();
        tf.setFont(new Font("Serif", Font.BOLD, 22));
        tf.setBounds(300,100,400,30);
        add(tf);


        JLabel accNo = new JLabel("Account/Card number: ");
        accNo.setFont(new Font("Serif", Font.BOLD, 22));
        accNo.setBounds(30,150,400,30);
        add(accNo);

        cF = new JTextField();
        cF.setFont(new Font("Serif", Font.BOLD, 22));
        cF.setBounds(300, 150, 400, 30);
        add(cF);



        JLabel selectMedium = new JLabel("Select Deposit Medium: ");
        selectMedium.setFont(new Font("Serif", Font.BOLD, 22));
        selectMedium.setBounds(30,200,250,30);
        add(selectMedium);

        String [] meth = {"","Bikash","Nagad","Rocket","Bank Transfer","Card Transfer"};
        method = new JComboBox(meth);
        method.setFont(new Font("Serif", Font.BOLD, 22));
        method.setBounds(300,200,400,30);

        add(method);

        depositButton = new JButton("Deposit");
        depositButton.setFont(new Font("Serif", Font.BOLD, 22));
        depositButton.setBounds(450,270,200,30);
        depositButton.addActionListener(this);
        add(depositButton);

        cancelButton = new JButton("Back");
        cancelButton.setFont(new Font("Serif", Font.BOLD, 22));
        cancelButton.setBounds(450,320,200,30);
        cancelButton.addActionListener(this);
        add(cancelButton);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae){

        String methodName = (String)method.getSelectedItem();
        String accNo = cF.getText();
        String amount = tf.getText();
        String type = "Deposit";
        String pin = pass;
        
        if(ae.getSource() == depositButton){
                if (methodName.equals("Bikash") || methodName.equals("Nagad") || methodName.equals("Rocket") || methodName.equals("Bank Transfer") || methodName.equals("Card Transfer")) {
                    try{
                        Date date = new Date();

                        Connect c = new Connect();
                        String query = "insert into transaction values('"+pin+"', '"+date+"', '"+type+"', '"+amount+"')";
                        c.st.executeUpdate(query);

                        JOptionPane.showMessageDialog(null,"Taka "+amount+" Deposited Successful");


                    }catch(Exception e){
                        System.out.println(e);
                    }

                    new SignIn(pass).setVisible(true);
                    setVisible(false);
                } else {
                    JOptionPane.showMessageDialog(null,"Select deposit operation");

                }

        }else if(ae.getSource() == cancelButton){
            setVisible(false);
            new SignIn(pass).setVisible(true);

        }

    }


}
