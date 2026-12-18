package registration;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
public class SRF extends JFrame implements ActionListener {
	static final String DB_URL = "jdbc:oracle:thin:@localhost:1539/orcl";
    static final String USER = "system";
    static final String PASS = "Pass#123";
    JLabel title, nameLabel, emailLabel, passLabel, addrLabel, genderLabel, hobbiesLabel, courseLabel, countyLabel;
    JTextField nameText, emailText;
    JPasswordField passText;
    JTextArea addrText;
    JRadioButton male, female;
    ButtonGroup genderGroup;
    JCheckBox javacheck, pythonCheck, Webcheck;
    JList<String> courseList;
    JComboBox<String> CountyCombo;
    JButton register, clear, viewData;
    public SRF() {
        setTitle("SRF");
        setSize(650, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        title = new JLabel("Student Registration Form");
        title.setBounds(220, 20, 250, 30);
        add(title);
        nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 80, 100, 25);
        add(nameLabel);
        nameText = new JTextField();
        nameText.setBounds(150, 80, 200, 25);
        add(nameText);
        emailLabel = new JLabel("Email:");
        emailLabel.setBounds(50, 120, 100, 25);
        add(emailLabel);
        emailText = new JTextField();
        emailText.setBounds(150, 120, 200, 25);
        add(emailText);
        passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 160, 100, 25);
        add(passLabel);
        passText = new JPasswordField();
        passText.setBounds(150, 160, 200, 25);
        add(passText);
        addrLabel = new JLabel("Address:");
        addrLabel.setBounds(50, 200, 100, 25);
        add(addrLabel);
        addrText = new JTextArea();
        addrText.setBounds(150, 200, 200, 60);
        add(addrText);
        genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(50, 280, 100, 25);
        add(genderLabel);
        male = new JRadioButton("Male");
        male.setBounds(150, 280, 70, 25);
        add(male);
        female = new JRadioButton("Female");
        female.setBounds(230, 280, 80, 25);
        add(female);
        genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);
        hobbiesLabel = new JLabel("Hobbies:");
        hobbiesLabel.setBounds(50, 320, 100, 25);
        add(hobbiesLabel);
        javacheck = new JCheckBox("Java");
        javacheck.setBounds(150, 320, 60, 25);
        add(javacheck);
        pythonCheck = new JCheckBox("Python");
        pythonCheck.setBounds(220, 320, 70, 25);
        add(pythonCheck);
        Webcheck = new JCheckBox("Web Design");
        Webcheck.setBounds(300, 320, 100, 25);
        add(Webcheck);
        courseLabel = new JLabel("Course:");
        courseLabel.setBounds(50, 370, 100, 25);
        add(courseLabel);
        String[] courses = {"Java Programming", "Python Programming", "Web Development", "Data science"};
        courseList = new JList<>(courses);
        JScrollPane coursescroll = new JScrollPane(courseList);
        coursescroll.setBounds(150, 370, 200, 70);
        add(coursescroll);
        countyLabel = new JLabel("Country:");
        countyLabel.setBounds(50, 460, 100, 25);
        add(countyLabel);
        String[] countries = {"India", "USA", "UK", "Canada"};
        CountyCombo = new JComboBox<>(countries);
        CountyCombo.setBounds(150, 460, 200, 25);
        add(CountyCombo);
        register = new JButton("Register");
        register.setBounds(150, 520, 90, 30);
        add(register);
        clear = new JButton("Clear");
        clear.setBounds(260, 520, 90, 30);
        add(clear);
        viewData = new JButton("View Data");
        viewData.setBounds(370, 520, 100, 30);
        add(viewData);
        register.addActionListener(this);
        clear.addActionListener(this);
        viewData.addActionListener(this);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == register) {
            String name = nameText.getText();
            String email = emailText.getText();
            String password = new String(passText.getPassword());
            String address = addrText.getText();
            String gender = "Not Selected";    
            if (male.isSelected()) {
                gender = "Male";
            } else if (female.isSelected()) {
                gender = "Female";
            }
            StringBuilder hobbies = new StringBuilder();
            if (javacheck.isSelected()) hobbies.append("Java ");
            if (pythonCheck.isSelected()) hobbies.append("Python ");
            if (Webcheck.isSelected()) hobbies.append("Web Design ");
            String selectedCourse = courseList.getSelectedValue();
            String selectedCountry = (String) CountyCombo.getSelectedItem();
            try {
                Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
                String query = "INSERT INTO student1 (name, email, password, address, gender, hobbies, course, country) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement pstmt = conn.prepareStatement(query);
                pstmt.setString(1, name);
                pstmt.setString(2, email);
                pstmt.setString(3, password);
                pstmt.setString(4, address);
                pstmt.setString(5, gender);
                pstmt.setString(6, hobbies.toString().trim());
                pstmt.setString(7, selectedCourse);
                pstmt.setString(8, selectedCountry); 
                pstmt.executeUpdate();
                JOptionPane.showMessageDialog(this, "FORM REGISTERED & SAVED TO DATABASE SUCCESSFULLY!");               
                pstmt.close();
                conn.close();
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
            }
        } 
        else if (e.getSource() == clear) {
            nameText.setText("");
            emailText.setText("");
            passText.setText("");
            addrText.setText("");
            genderGroup.clearSelection();
            javacheck.setSelected(false);
            pythonCheck.setSelected(false);
            Webcheck.setSelected(false);
            courseList.clearSelection();
            CountyCombo.setSelectedIndex(0);
        } else if (e.getSource() == viewData) {
            try {
            	DriverManager.setLoginTimeout(5);
                Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
                String query = "SELECT name, email, address, gender, course, country FROM student1";
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(query);               
                System.out.println("--- Registered Students ---");
                boolean hasData = false;           
                while (rs.next()) {
                    hasData = true;
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Email: " + rs.getString("email"));
                    System.out.println("Address: " + rs.getString("address"));
                    System.out.println("Gender: " + rs.getString("gender"));
                    System.out.println("Course: " + rs.getString("course"));
                    System.out.println("Country: " + rs.getString("country"));
                    System.out.println("----------------------------");
                }              
                if (!hasData) {
                    System.out.println("No student records found.");
                }                
                rs.close();
                stmt.close();
                conn.close();             
                JOptionPane.showMessageDialog(this, "Records printed to  console!");
                      }
            catch (Exception ex) {
                ex.printStackTrace();
                System.err.println("Database Error: " + ex.getMessage());
                JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
            }
        }
  }
    public static void main(String[] args) {
        new SRF();
    }
}