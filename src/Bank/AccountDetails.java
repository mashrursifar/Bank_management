package Bank;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class AccountDetails extends JFrame implements ActionListener {

    Random random = new Random();
    String cardNumber =""+ Math.abs(random.nextLong(99999999L) + 1405242000000000L);
    String pin = ""+ Math.abs(random.nextLong(8741L) + 1251L);

    JButton submit, cancel;
    JRadioButton savings, current, student, foreign;
    JCheckBox agg, atm, internetBanking, creditCard, checkBook, emailAlert, eStatement;
    String formNo;

    AccountDetails(String formNo) {

        this.formNo = formNo;
        setLayout(null);
        setTitle("Account Details");
        setSize(1000,900);
        getContentPane().setBackground(Color.WHITE);;
        setLocation(400,30);


        JLabel accountDetails = new JLabel("Account Details");
        accountDetails.setFont(new Font("Arial",Font.BOLD,38));
        accountDetails.setBounds(350,50,800,40);
        add(accountDetails);

        JLabel accountTyoe = new JLabel("Account Type:");
        accountTyoe.setFont(new Font("Arial",Font.BOLD,24));
        accountTyoe.setBounds(60,150,200,30);
        add(accountTyoe);

        savings = new JRadioButton("Savings Account");
        savings.setFont(new Font("Arial",Font.BOLD,18));
        savings.setBounds(250,190,200,30);
        savings.setBackground(Color.WHITE);
        add(savings);

        current = new JRadioButton("Current Account");
        current.setFont(new Font("Arial",Font.BOLD,18));
        current.setBounds(250,230,200,30);
        current.setBackground(Color.WHITE);
        add(current);

        student = new JRadioButton("Student Account");
        student.setFont(new Font("Arial",Font.BOLD,18));
        student.setBounds(550,230,200,30);
        student.setBackground(Color.WHITE);
        add(student);

        foreign = new JRadioButton("Foreign Currency Account");
        foreign.setFont(new Font("Arial",Font.BOLD,18));
        foreign.setBounds(550,190,300,30);
        foreign.setBackground(Color.WHITE);
        add(foreign);

        ButtonGroup bg = new ButtonGroup();
        bg.add(savings);
        bg.add(current);
        bg.add(student);
        bg.add(foreign);

        JLabel cardNumber = new JLabel("Card Number:");
        cardNumber.setFont(new Font("Arial",Font.BOLD,24));
        cardNumber.setBounds(60,280,200,30);
        add(cardNumber);

        JLabel cardDemo = new JLabel("xxxx-xxxx-xxxx-xxxx");
        cardDemo.setFont(new Font("Arial",Font.BOLD,24));
        cardDemo.setBounds(300,280,400,30);
        add(cardDemo);

        JLabel cardDetails = new JLabel("(Your 16 digit-card number)");
        cardDetails.setFont(new Font("Arial",Font.BOLD,16));
        cardDetails.setBounds(60,320,300,20);
        add(cardDetails);

        JLabel pin = new JLabel("Pin Number:");
        pin.setFont(new Font("Arial",Font.BOLD,24));
        pin.setBounds(60,360,200,30);
        add(pin);

        JLabel pinDetails = new JLabel("(4-digit password)");
        pinDetails.setFont(new Font("Arial",Font.BOLD,16));
        pinDetails.setBounds(60,390,200,30);
        add(pinDetails);


        JLabel pinDemo = new JLabel("xxxx");
        pinDemo.setFont(new Font("Arial",Font.BOLD,24));
        pinDemo.setBounds(300,360,400,30);
        add(pinDemo);

        JLabel service = new JLabel("Service Required:");
        service.setFont(new Font("Arial",Font.BOLD,24));
        service.setBounds(60,440,300,30);
        add(service);

        atm = new JCheckBox("ATM");
        atm.setFont(new Font("Arial",Font.BOLD,22));
        atm.setBounds(70,500,200,30);
        atm.setBackground(Color.WHITE);
        add(atm);

        creditCard = new JCheckBox("Credit Card");
        creditCard.setFont(new Font("Arial",Font.BOLD,22));
        creditCard.setBounds(70,550,200,30);
        creditCard.setBackground(Color.WHITE);
        add(creditCard);

        checkBook = new JCheckBox("Cheque Book");
        checkBook.setFont(new Font("Arial",Font.BOLD,22));
        checkBook.setBounds(70,600,200,30);
        checkBook.setBackground(Color.WHITE);
        add(checkBook);

        internetBanking = new JCheckBox("Internet Banking");
        internetBanking.setFont(new Font("Arial",Font.BOLD,22));
        internetBanking.setBounds(350,500,200,30);
        internetBanking.setBackground(Color.WHITE);
        add(internetBanking);

        emailAlert = new JCheckBox("Email Alert");
        emailAlert.setFont(new Font("Arial",Font.BOLD,22));
        emailAlert.setBounds(350,550,200,30);
        emailAlert.setBackground(Color.WHITE);
        add(emailAlert);

        eStatement = new JCheckBox("E-Statement");
        eStatement.setFont(new Font("Arial",Font.BOLD,22));
        eStatement.setBounds(350,600,200,30);
        eStatement.setBackground(Color.WHITE);
        add(eStatement);

        agg = new JCheckBox("I hereby declares that all the above details are correct to the best of my knowledge.");
        agg.setFont(new Font("Arial",Font.BOLD,16));
        agg.setBounds(70,700,800,30);
        agg.setBackground(Color.WHITE);
        add(agg);

        submit = new JButton("Submit");
        submit.setFont(new Font("Arial",Font.BOLD,22));
        submit.setBounds(300,780,200,30);
        submit.setBackground(Color.WHITE);
        submit.addActionListener(this);
        add(submit);

        cancel = new JButton("Cancel");
        cancel.setFont(new Font("Arial",Font.BOLD,22));
        cancel.setBounds(700,780,200,30);
        cancel.setBackground(Color.WHITE);
        cancel.addActionListener(this);
        add(cancel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae){
        if (ae.getSource() == submit){

            String accountType = null;
            String atmStatus = null;
            String internetBankingStatus = null;
            String eStatementStatus = null;
            String creditCardStatus = null;
            String checkBookStatus = null;
            String emailStatus = null;


            if(savings.isSelected()){
                accountType = "Savings Account";
            }else if(current.isSelected()){
                accountType = "Current Account";
            }else if(student.isSelected()){
                accountType = "Student Account";
            }else if(foreign.isSelected()){
                accountType = "Foreign Currency Account";
            }

            if(atm.isSelected()){
                atmStatus = "Yes";
            }else{
                atmStatus = "No";
            }

            if(internetBanking.isSelected()){
                internetBankingStatus = "Yes";
            }else{
                internetBankingStatus = "No";
            }

            if(creditCard.isSelected()){
                creditCardStatus = "Yes";
            }else {
                creditCardStatus = "No";
            }

            if(checkBook.isSelected()){
                checkBookStatus = "Yes";
            }else{
                checkBookStatus = "No";
            }
            if(emailAlert.isSelected()){
                emailStatus = "Yes";
            }else{
                emailStatus = "No";
            }

            if(eStatement.isSelected()){
                eStatementStatus = "Yes";
            }else{
                eStatementStatus = "No";
            }



            try{
                if(!agg.isSelected()){
                    JOptionPane.showMessageDialog(null,"For getting our services you need to agree to our terms & conditions");
                } else if(!(savings.isSelected() || current.isSelected() || student.isSelected() || foreign.isSelected() )){
                    JOptionPane.showMessageDialog(null, "Please select your account type.");
                } else if (!(atm.isSelected() || internetBanking.isSelected() || creditCard.isSelected() || checkBook.isSelected() || emailAlert.isSelected() || eStatement.isSelected())) {
                    JOptionPane.showMessageDialog(null, "You have to choose at least one services among them.");
                }else {
                    JOptionPane.showMessageDialog(null, "Card No: "+cardNumber+"\nPin         : "+pin+"\n\n Please Note your CARD NUMBER & PIN");
                    Connect c = new Connect();
                    String query = null;
                    String login = null;
                    query = "insert into account_details values ('" + formNo + "','" + accountType + "','" + atmStatus + "','" + internetBankingStatus + "','" + creditCardStatus + "','" + emailStatus + "','" + checkBookStatus + "','" + eStatementStatus + "', '" + cardNumber + "','" + pin + "')";
                    login = "insert into log values ('" + cardNumber + "','" + pin + "')";

                    c.st.executeUpdate(query);
                    c.st.executeUpdate(login);
                }


                setVisible(false);
                new Deposit(pin);
//                new Login();
            } catch (Exception e) {
                System.out.println(e);
            }
        }else if (ae.getSource() == cancel){

            setVisible(false);
            new Login();
        }

    }

    public static void main(String[] args) {
        new AccountDetails("");
    }

}
