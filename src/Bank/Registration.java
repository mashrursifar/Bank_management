package Bank;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;


import com.toedter.calendar.JDateChooser;

public class Registration extends JFrame implements ActionListener {

    int num;
    JButton next;
    JTextField nameField,motherField,fatherField,emailField, phoneField,addressField,cityField,countryField,postalField;
    JRadioButton married, unmarried, others, male, female, other;
    JDateChooser calendar;

    Registration(String fNum){

        setLayout(null);
        setTitle("Registration");
        setSize(1000,900);
        getContentPane().setBackground(Color.WHITE);;
        setLocation(400,30);

        Random random = new Random();
        num = random.nextInt(9999);
        JLabel applicant = new JLabel("Application From No: "+num);
        applicant.setFont(new Font("Arial",Font.BOLD,38));
        applicant.setBounds(250,50,800,40);
        add(applicant);

        JLabel page = new JLabel("Personal Information");
        page.setFont(new Font("Arial",Font.BOLD,28));
        page.setBounds(350,120,300,30);
        add(page);

        JLabel name = new JLabel("Name: ");
        name.setFont(new Font("Arial",Font.BOLD,18));
        name.setBounds(50,200,100,30);
        add(name);

        nameField = new JTextField();
        nameField.setFont(new Font("Arial",Font.BOLD,18));
        nameField.setBounds(300,200,500,30);
        add(nameField);

        JLabel fatherName = new JLabel("Father Name: ");
        fatherName.setFont(new Font("Arial",Font.BOLD,18));
        fatherName.setBounds(50,250,300,30);
        add(fatherName);

        fatherField = new JTextField();
        fatherField.setFont(new Font("Arial",Font.BOLD,18));
        fatherField.setBounds(300,250,500,30);
        add(fatherField);

        JLabel motherName = new JLabel("Mother Name: ");
        motherName.setFont(new Font("Arial",Font.BOLD,18));
        motherName.setBounds(50,300,300,30);
        add(motherName);

        motherField = new JTextField();
        motherField.setFont(new Font("Arial",Font.BOLD,18));
        motherField.setBounds(300,300,500,30);
        add(motherField);

        JLabel birth = new JLabel("Date of Birth: ");
        birth.setFont(new Font("Arial",Font.BOLD,18));
        birth.setBounds(50,350,300,30);
        add(birth);

        calendar = new JDateChooser();
        calendar.setBounds(300,350,500,30);
        calendar.setFont(new Font("Arial",Font.BOLD,18));
        add(calendar);


        JLabel gender = new JLabel("Gender: ");
        gender.setFont(new Font("Arial",Font.BOLD,18));
        gender.setBounds(50,400,300,30);
        add(gender);

        male = new JRadioButton("Male");
        male.setFont(new Font("Arial",Font.BOLD,18));
        male.setBounds(350,400,100,30);
        male.setBackground(Color.WHITE);
        add(male);

        female = new JRadioButton("Female");
        female.setFont(new Font("Arial",Font.BOLD,18));
        female.setBounds(500,400,100,30);
        female.setBackground(Color.WHITE);
        add(female);

        other = new JRadioButton("Others");
        other.setFont(new Font("Arial",Font.BOLD,18));
        other.setBounds(650,400,100,30);
        other.setBackground(Color.WHITE);
        add(other);

        ButtonGroup genderG = new ButtonGroup();
        genderG.add(male);
        genderG.add(female);
        genderG.add(other);

        JLabel email = new JLabel("Email: ");
        email.setFont(new Font("Arial",Font.BOLD,18));
        email.setBounds(50,450,300,30);
        add(email);

        emailField = new JTextField();
        emailField.setFont(new Font("Arial",Font.BOLD,18));
        emailField.setBounds(300,450,500,30);
        add(emailField);

        JLabel mStatus = new JLabel("Marital Status: ");
        mStatus.setFont(new Font("Arial",Font.BOLD,18));
        mStatus.setBounds(50,500,300,30);
        add(mStatus);

        married = new JRadioButton("Married");
        married.setFont(new Font("Arial",Font.BOLD,18));
        married.setBounds(350,500,100,30);
        married.setBackground(Color.WHITE);
        add(married);

        unmarried = new JRadioButton("Unmarried");
        unmarried.setFont(new Font("Arial",Font.BOLD,18));
        unmarried.setBounds(500,500,150,30);
        unmarried.setBackground(Color.WHITE);
        add(unmarried);

        others = new JRadioButton("Others");
        others.setFont(new Font("Arial",Font.BOLD,18));
        others.setBounds(650,500,100,30);
        others.setBackground(Color.WHITE);
        add(others);

        ButtonGroup mStatusGroup = new ButtonGroup();
        mStatusGroup.add(married);
        mStatusGroup.add(unmarried);
        mStatusGroup.add(others);

        JLabel phone = new JLabel("Mobile Number: ");
        phone.setFont(new Font("Arial",Font.BOLD,18));
        phone.setBounds(50,550,300,30);
        add(phone);

        phoneField = new JTextField();
        phoneField.setFont(new Font("Arial",Font.BOLD,18));
        phoneField.setBounds(300,550,500,30);
        add(phoneField);

        JLabel address = new JLabel("Address: ");
        address.setFont(new Font("Arial",Font.BOLD,18));
        address.setBounds(50,600,300,30);
        add(address);

        addressField = new JTextField();
        addressField.setFont(new Font("Arial",Font.BOLD,18));
        addressField.setBounds(300,600,500,30);
        add(addressField);

        JLabel postalCode = new JLabel("Postal Code: ");
        postalCode.setFont(new Font("Arial",Font.BOLD,18));
        postalCode.setBounds(50,650,300,30);
        add(postalCode);

        postalField = new JTextField();
        postalField.setFont(new Font("Arial",Font.BOLD,18));
        postalField.setBounds(300,650,500,30);
        add(postalField);

        JLabel city = new JLabel("City: ");
        city.setFont(new Font("Arial",Font.BOLD,18));
        city.setBounds(50,700,300,30);
        add(city);

        cityField = new JTextField();
        cityField.setFont(new Font("Arial",Font.BOLD,18));
        cityField.setBounds(300,700,500,30);
        add(cityField);

        JLabel country = new JLabel("Country: ");
        country.setFont(new Font("Arial",Font.BOLD,18));
        country.setBounds(50,750,300,30);
        add(country);

        countryField = new JTextField();
        countryField.setFont(new Font("Arial",Font.BOLD,18));
        countryField.setBounds(300,750,500,30);
        add(countryField);



        next = new JButton("Next");
        next.setFont(new Font("Arial",Font.BOLD,28));
        next.setBounds(850,800,100,30);
        next.addActionListener(this);
        add(next);




        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae){

//        JTextField nameField,motherField,fatherField,emailField, phoneField,addressField,cityField,countryField,postalField;

        String formNo = "" + num;
        String name = nameField.getText();
        String father = fatherField.getText();
        String mother = motherField.getText();
        String email = emailField.getText();
        String phone = "" + phoneField.getText();
        String address = addressField.getText();
        String city = cityField.getText();
        String country = countryField.getText();
        String postalCode = "" + postalField.getText();
        String bDate = ((JTextField)(calendar.getDateEditor().getUiComponent())).getText();
        String gender = null;
        String mStatus = null;

        if(male.isSelected()){
            gender = "Male";
        } else if (female.isSelected()) {
            gender = "Female";
        }else{
            gender = "others";
        }

        if(married.isSelected()){
            mStatus = "Married";
        } else if (unmarried.isSelected()) {
            mStatus = "Unmarried";
        }else{
            mStatus = "others";
        }



        try {
            if (name.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter your name!");
            }
             else if (father.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter your father name!");
            } else if (mother.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter your mother name!");
            } else if (email.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter your email!");
            } else if (phone.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter your phone number!");
            } else if (address.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter your address!");
            } else if (city.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter your city name!");
            } else if (country.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter your country!");
            } else if (postalCode.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter your postal code!");
            } else if (bDate.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter your birth date!");
            } else if (!(male.isSelected() || female.isSelected() || other.isSelected())) {
                JOptionPane.showMessageDialog(null, "Please select your gender!");
            } else if (!(married.isSelected() || unmarried.isSelected() || others.isSelected())) {
                JOptionPane.showMessageDialog(null, "Please select your marital status!");
            }
            else {

                Connect c = new Connect();
                String query;
                query = "insert into signup values ('" + formNo + "','" + name + "','" + father + "','" + mother + "','" + bDate + "','" + email + "','" + phone + "','" + gender + "','" + mStatus + "','" + address + "','" + postalCode + "','" + city + "','" + country + "')";

                c.st.executeUpdate(query);

                new RegistrationTwo(formNo);
                setVisible(false);
            }
        }catch (Exception e){
            JOptionPane.showMessageDialog(null, e);
        }

    }




}
