package Bank;
import javax.naming.Name;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class SignIn extends JFrame implements ActionListener {

    String pass;
    JButton logout,eStatement, sendMoney, mobileRecharge, cashOut, addMoney, billPay, payment, pinChange, loanT, balance;
    SignIn(String pass){

        this.pass = pass;
        setLayout(null);
        setTitle("DashBoard");
        setSize(800,800);
        setLocation(450,60);
        getContentPane().setBackground(Color.WHITE);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Icon/NextGen.png"));
        Image i2 = i1.getImage().getScaledInstance(150,150,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);

        JLabel label = new JLabel(i3);
        label.setBounds(10,10,150,150);
        add(label);

        JLabel bankName = new JLabel("NextGen Bank");
        bankName.setFont(new Font("Arial",Font.BOLD,38));
        bankName.setBounds(200,30,400,100);
        add(bankName);
        String formNo = null;
        String cardNo = null;
        try {
            Connect c = new Connect();
            ResultSet rs = c.st.executeQuery("SELECT * FROM  account_details WHERE pin = '"+pass+"'");
            while(rs.next()){
                formNo = rs.getString("formno");

                cardNo = rs.getString("cardnumber");

            }
        } catch (Exception e) {
            System.out.println(e);
        }

        String nameOut = null ;
        String emailOut = null;

        try {
            Connect c1 = new Connect();
            ResultSet rs = c1.st.executeQuery("SELECT * FROM  signup WHERE formno = '"+formNo+"'");
            while(rs.next()){
                nameOut = rs.getString("name");

                emailOut = rs.getString("email");
            }

        } catch (Exception e) {
            System.out.println(e);
        }


        JLabel name = new JLabel(nameOut);
        name.setFont(new Font("MV Boli",Font.PLAIN,22));
        name.setBounds(200,130,300,30);
        add(name);

        JLabel card = new JLabel(cardNo);
        card.setFont(new Font("MV Boli",Font.PLAIN,22));
        card.setBounds(200,155,300,30);
        add(card);

        JLabel email = new JLabel(emailOut);
        email.setFont(new Font("MV Boli",Font.PLAIN,14));
        email.setBounds(200,180,300,30);
        add(email);

        balance = new JButton("Balance");
        balance.setFont(new Font("Cooper Black",Font.PLAIN,24));
        balance.setBounds(300,230,200,40);
        balance.setBackground(Color.WHITE);
        balance.addActionListener(this);
        add(balance);


        ImageIcon send = new ImageIcon(ClassLoader.getSystemResource("Icon/Send_Money.png"));
        Image send1 = send.getImage().getScaledInstance(200,150,Image.SCALE_DEFAULT);
        ImageIcon send2 = new ImageIcon(send1);

        JLabel s = new JLabel(send2);
        s.setBounds(90,250,100,150);
        add(s);

        sendMoney = new JButton("Send Money");
        sendMoney.setFont(new Font("Cooper Black",Font.PLAIN,18));
        sendMoney.setBounds(50,350,200,30);
        sendMoney.setBackground(Color.WHITE);
        sendMoney.addActionListener(this);
        add(sendMoney);

        ImageIcon mobile = new ImageIcon(ClassLoader.getSystemResource("Icon/Mobile_reacharge.png"));
        Image mobile1 = mobile.getImage().getScaledInstance(200,150,Image.SCALE_DEFAULT);
        ImageIcon mobile2 = new ImageIcon(mobile1);

        JLabel m = new JLabel(mobile2);
        m.setBounds(350,230,100,150);
        add(m);

        mobileRecharge = new JButton("Mobile Recharge");
        mobileRecharge.setFont(new Font("Cooper Black",Font.PLAIN,18));
        mobileRecharge.setBounds(300,350,200,30);
        mobileRecharge.setBackground(Color.WHITE);
        mobileRecharge.addActionListener(this);
        add(mobileRecharge);

        ImageIcon cash = new ImageIcon(ClassLoader.getSystemResource("Icon/Cash_Out.png"));
        Image cash1 = cash.getImage().getScaledInstance(200,150,Image.SCALE_DEFAULT);
        ImageIcon cash2 = new ImageIcon(cash1);

        JLabel ca = new JLabel(cash2);
        ca.setBounds(600,240,100,150);
        add(ca);

        cashOut = new JButton("Withdraw");
        cashOut.setFont(new Font("Cooper Black",Font.PLAIN,18));
        cashOut.setBounds(540,350,200,30);
        cashOut.setBackground(Color.WHITE);
        cashOut.addActionListener(this);
        add(cashOut);

        ImageIcon add = new ImageIcon(ClassLoader.getSystemResource("Icon/Add_Money.png"));
        Image add1 = add.getImage().getScaledInstance(200,150,Image.SCALE_DEFAULT);
        ImageIcon add2 = new ImageIcon(add1);

        JLabel ad = new JLabel(add2);
        ad.setBounds(90,360,100,150);
        add(ad);

        addMoney = new JButton("Add Money");
        addMoney.setFont(new Font("Cooper Black",Font.PLAIN,18));
        addMoney.setBounds(50,470,200,30);
        addMoney.setBackground(Color.WHITE);
        addMoney.addActionListener(this);
        add(addMoney);

        ImageIcon bill = new ImageIcon(ClassLoader.getSystemResource("Icon/BillPay.png"));
        Image bill1 = bill.getImage().getScaledInstance(200,150,Image.SCALE_DEFAULT);
        ImageIcon bill2 = new ImageIcon(bill1);

        JLabel bil = new JLabel(bill2);
        bil.setBounds(340,360,100,150);
        add(bil);

        billPay = new JButton("Bill Pay");
        billPay.setFont(new Font("Cooper Black",Font.PLAIN,18));
        billPay.setBounds(300,470,200,30);
        billPay.setBackground(Color.WHITE);
        billPay.addActionListener(this);
        add(billPay);

        ImageIcon pay = new ImageIcon(ClassLoader.getSystemResource("Icon/Payment.png"));
        Image pay1 = pay.getImage().getScaledInstance(200,150,Image.SCALE_DEFAULT);
        ImageIcon pay2 = new ImageIcon(pay1);

        JLabel pa = new JLabel(pay2);
        pa.setBounds(590,360,100,150);
        add(pa);

        payment = new JButton("Payment");
        payment.setFont(new Font("Cooper Black",Font.PLAIN,18));
        payment.setBounds(540,470,200,30);
        payment.setBackground(Color.WHITE);
        payment.addActionListener(this);
        add(payment);

        ImageIcon pin = new ImageIcon(ClassLoader.getSystemResource("Icon/PIN.png"));
        Image pin1 = pin.getImage().getScaledInstance(200,150,Image.SCALE_DEFAULT);
        ImageIcon pin2 = new ImageIcon(pin1);

        JLabel pi = new JLabel(pin2);
        pi.setBounds(90,480,100,150);
        add(pi);

        pinChange = new JButton("Change Pin");
        pinChange.setFont(new Font("Cooper Black",Font.PLAIN,18));
        pinChange.setBounds(50,590,200,30);
        pinChange.setBackground(Color.WHITE);
        pinChange.addActionListener(this);
        add(pinChange);

        ImageIcon loan = new ImageIcon(ClassLoader.getSystemResource("Icon/Loan.png"));
        Image loan1 = loan.getImage().getScaledInstance(200,150,Image.SCALE_DEFAULT);
        ImageIcon loan2 = new ImageIcon(loan1);

        JLabel ln = new JLabel(loan2);
        ln.setBounds(340,490,100,150);
        add(ln);

        loanT = new JButton("Take Loan");
        loanT.setFont(new Font("Cooper Black",Font.PLAIN,18));
        loanT.setBounds(300,590,200,30);
        loanT.setBackground(Color.WHITE);
        loanT.addActionListener(this);
        add(loanT);

        ImageIcon eS = new ImageIcon(ClassLoader.getSystemResource("Icon/eStatement.png"));
        Image eS1 = eS.getImage().getScaledInstance(100,90,Image.SCALE_DEFAULT);
        ImageIcon eS2 = new ImageIcon(eS1);

        JLabel es = new JLabel(eS2);
        es.setBounds(590,500,100,90);
        add(es);

        eStatement = new JButton("E Statement");
        eStatement.setFont(new Font("Cooper Black",Font.PLAIN,18));
        eStatement.setBounds(540,590,200,30);
        eStatement.setBackground(Color.WHITE);
        eStatement.addActionListener(this);
        add(eStatement);

        ImageIcon log = new ImageIcon(ClassLoader.getSystemResource("Icon/log.png"));
        Image log1 = log.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon log2 = new ImageIcon(log1);

        JLabel lo = new JLabel(log2);
        lo.setBounds(590,610,100,100);
        add(lo);

        logout = new JButton("Log Out");
        logout.setFont(new Font("Cooper Black",Font.PLAIN,18));
        logout.setBounds(540,710,200,30);
        logout.setBackground(Color.WHITE);
        logout.addActionListener(this);
        add(logout);


        setUndecorated(true);
        setVisible(true);

    }

    public void actionPerformed(ActionEvent ae){

        if(ae.getSource()== logout){
            System.exit(0);
        }else if(ae.getSource()== sendMoney){
            new SendMoney(pass);
            setVisible(false);
        }else if (ae.getSource()== mobileRecharge){
            new MobileRecharge(pass);
            setVisible(false);

        }else if (ae.getSource()== cashOut) {
                new Withdraw(pass);
                setVisible(false);
        } else if (ae.getSource()== addMoney) {
            new Deposit(pass);
            setVisible(false);
        } else if (ae.getSource()== billPay) {
            new BillPay(pass);
            setVisible(false);
        } else if (ae.getSource()== payment) {
            new Payment(pass);
            setVisible(false);
        } else if (ae.getSource()== pinChange) {
            new ChangePin(pass);
            setVisible(false);

        } else if (ae.getSource()== loanT) {
            new Loan(pass);
            setVisible(false);

        }else if (ae.getSource() == balance) {
            new Balance(pass);
        }else if (ae.getSource() == eStatement){
            new Estatement(pass).setVisible(true);
            setVisible(false);
        }

    }

}
