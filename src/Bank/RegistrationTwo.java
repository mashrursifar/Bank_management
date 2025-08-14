package Bank;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegistrationTwo extends JFrame implements ActionListener {
    JButton next;
    JTextField nIDField, relationField, nomineeField, nNIDField;

    JComboBox religionBox, educationBox, incomeBox, occupationBox;
    JRadioButton yes, no;

    String formNo;

    RegistrationTwo(String formNo){
        this.formNo = formNo;
        setLayout(null);
        setTitle("Registration");
        setSize(1000,900);
        setLocation(400,30);
        getContentPane().setBackground(Color.WHITE);

        JLabel reg = new JLabel("Additional Details");
        reg.setFont(new Font("Arial",Font.BOLD,28));
        reg.setBounds(370,100,350,30);
        add(reg);



        JLabel religion = new JLabel("Religion:");
        religion.setFont(new Font("Arial",Font.BOLD,18));
        religion.setBounds(50,200,300,30);
        add(religion);

        String [] rel = {"","Muslim", "Hindu","Cristian","Others"};
        religionBox = new JComboBox(rel);
        religionBox.setFont(new Font("Arial",Font.BOLD,18));
        religionBox.setBounds(350,200,500,30);
        add(religionBox);


        JLabel education = new JLabel("Educational Qualification:");
        education.setFont(new Font("Arial",Font.BOLD,18));
        education.setBounds(50,270,300,30);
        add(education);

        String []edu = {"","Graduate", "Under Graduate","HSC or Bellow"};
        educationBox = new JComboBox(edu);
        educationBox.setFont(new Font("Arial",Font.BOLD,18));
        educationBox.setBounds(350,270,500,30);
        add(educationBox);

        JLabel occupation = new JLabel("Occupation:");
        occupation.setFont(new Font("Arial",Font.BOLD,18));
        occupation.setBounds(50,340,300,30);
        add(occupation);

        String []ocu = {"","Student", "Businessman","Teacher","Others"};
        occupationBox = new JComboBox(ocu);
        occupationBox.setFont(new Font("Arial",Font.BOLD,18));
        occupationBox.setBounds(350,340,500,30);
        add(occupationBox);

        JLabel income = new JLabel("Income:");
        income.setFont(new Font("Arial",Font.BOLD,18));
        income.setBounds(50,410,300,30);
        add(income);

        String [] inc = {"","Above 500000","500000-100000","100000-50000","Below 50000"};
        incomeBox = new JComboBox(inc);
        incomeBox.setFont(new Font("Arial",Font.BOLD,18));
        incomeBox.setBounds(350,410,500,30);
        add(incomeBox);

        JLabel nID = new JLabel("NID Number:");
        nID.setFont(new Font("Arial",Font.BOLD,18));
        nID.setBounds(50,480,300,30);
        add(nID);

        nIDField = new JTextField();
        nIDField.setFont(new Font("Arial",Font.BOLD,18));
        nIDField.setBounds(350,480,500,30);
        add(nIDField);

        JLabel existingAcc = new JLabel("Existing Account:");
        existingAcc.setFont(new Font("Arial",Font.BOLD,18));
        existingAcc.setBounds(50,550,300,30);
        add(existingAcc);

        yes = new JRadioButton("Yes");
        yes.setFont(new Font("Arial",Font.BOLD,18));
        yes.setBounds(500,550,100,30);
        yes.setBackground(Color.WHITE);
        add(yes);

        no = new JRadioButton("No");
        no.setFont(new Font("Arial",Font.BOLD,18));
        no.setBounds(650,550,100,30);
        no.setBackground(Color.WHITE);
        add(no);

        ButtonGroup bg = new ButtonGroup();
        bg.add(yes);
        bg.add(no);

        JLabel nominee = new JLabel("Nominee's Name:");
        nominee.setFont(new Font("Arial",Font.BOLD,18));
        nominee.setBounds(50,610,300,30);
        add(nominee);

        nomineeField = new JTextField();
        nomineeField.setFont(new Font("Arial",Font.BOLD,18));
        nomineeField.setBounds(350,610,500,30);
        add(nomineeField);

        JLabel relation = new JLabel("Relation with Nominee:");
        relation.setFont(new Font("Arial",Font.BOLD,18));
        relation.setBounds(50,680,300,30);
        add(relation);

        relationField = new JTextField();
        relationField.setFont(new Font("Arial",Font.BOLD,18));
        relationField.setBounds(350,680,500,30);
        add(relationField);

        JLabel nNID = new JLabel("Nominee's NID Number:");
        nNID.setFont(new Font("Arial",Font.BOLD,18));
        nNID.setBounds(50,750,300,30);
        add(nNID);

        nNIDField = new JTextField();
        nNIDField.setFont(new Font("Arial",Font.BOLD,18));
        nNIDField.setBounds(350,750,500,30);
        add(nNIDField);


        next = new JButton("Next");
        next.setFont(new Font("Arial",Font.BOLD,28));
        next.setBounds(850,800,100,30);
        next.addActionListener(this);
        add(next);;


        setVisible(true);
    }

    public void actionPerformed (ActionEvent ae){

        String education = (String)educationBox.getSelectedItem();
        String occupation = (String)occupationBox.getSelectedItem();
        String religion = (String)religionBox.getSelectedItem();
        String income = (String)incomeBox.getSelectedItem();

        String nid = nIDField.getText();
        String relation = relationField.getText();
        String nominee = nomineeField.getText();
        String nNID = nNIDField.getText();
        String acc = null;

        if(yes.isSelected()){
            acc = "Yes";
        }else if(no.isSelected()){
            acc = "No";
        }

        try {
            if (religion.equals("")) {
                JOptionPane.showMessageDialog(null, "Please select your religion!");
            }
            else if (education.equals("")) {
                JOptionPane.showMessageDialog(null, "Please select your educational qualification!");
            } else if (occupation.equals("")) {
                JOptionPane.showMessageDialog(null, "Please select your occupation!");
            } else if (income.equals("")) {
                JOptionPane.showMessageDialog(null, "Please select your income field!");
            } else if (nid.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter your NID number!");
            } else if (!(yes.isSelected() || no.isSelected())) {
                JOptionPane.showMessageDialog(null, "Please select you have an existing account or not!");
            } else if (nominee.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter your nominee's name!");
            } else if (nNID.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter your nominee's NID number!");
            }
            else {


                Connect c = new Connect();
                String query;
                query = "insert into signuptwo values ('" + formNo + "','" + religion + "','" + education + "','" + occupation + "','" + income + "','" + nid + "','" + acc + "','" + nominee + "','" + relation + "','" + nNID + "')";

                c.st.executeUpdate(query);

                new AccountDetails(formNo);
                setVisible(false);
            }


        } catch (Exception e) {
            System.out.println(e);
        }



    }



}
