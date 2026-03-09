package UI;

import Connection.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegisterUI {

    public RegisterUI() {

        JFrame frame = new JFrame("Register User");
        frame.setSize(350, 300);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(null);

        JLabel title = new JLabel("Register New User", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBounds(60, 20, 220, 30);
        frame.add(title);

        JLabel userLbl = new JLabel("Username:");
        userLbl.setBounds(40, 80, 100, 25);
        frame.add(userLbl);

        JTextField userTxt = new JTextField();
        userTxt.setBounds(140, 80, 150, 25);
        frame.add(userTxt);

        JLabel passLbl = new JLabel("Password:");
        passLbl.setBounds(40, 120, 100, 25);
        frame.add(passLbl);

        JPasswordField passTxt = new JPasswordField();
        passTxt.setBounds(140, 120, 150, 25);
        frame.add(passTxt);

        JLabel roleLbl = new JLabel("Role:");
        roleLbl.setBounds(40, 160, 100, 25);
        frame.add(roleLbl);

        JComboBox<String> roleBox = new JComboBox<>(
                new String[]{"ADMIN", "STAFF", "STUDENT"});
        roleBox.setBounds(140, 160, 150, 25);
        frame.add(roleBox);

        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(120, 210, 100, 30);
        frame.add(registerBtn);

        // 🔐 REGISTER BUTTON ACTION
        registerBtn.addActionListener(e -> {
            try {
                String username = userTxt.getText().trim();
                String password = new String(passTxt.getPassword()).trim();
                String role = roleBox.getSelectedItem().toString();

                if (username.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Username & Password required");
                    return;
                }

                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO users(username, password, role) VALUES (?,?,?)");

                ps.setString(1, username);
                ps.setString(2, password); // trimmed plain password
                ps.setString(3, role);

                ps.executeUpdate();

                JOptionPane.showMessageDialog(frame, "User Registered Successfully");

                userTxt.setText("");
                passTxt.setText("");
                roleBox.setSelectedIndex(0);

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, "Error while registering user");
            }
        });

        frame.setVisible(true);
    }
}
