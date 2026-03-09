package UI;

import Connection.DBConnection;
import Session.Session;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class LoginUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("DataGuard - Login");
        frame.setSize(400, 300);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(null);

        JLabel title = new JLabel("DataGuard Login", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(100, 20, 200, 30);
        panel.add(title);

        JLabel userLbl = new JLabel("Username:");
        userLbl.setBounds(50, 80, 100, 25);
        panel.add(userLbl);

        JTextField userTxt = new JTextField();
        userTxt.setBounds(150, 80, 180, 25);
        panel.add(userTxt);

        JLabel passLbl = new JLabel("Password:");
        passLbl.setBounds(50, 120, 100, 25);
        panel.add(passLbl);

        JPasswordField passTxt = new JPasswordField();
        passTxt.setBounds(150, 120, 180, 25);
        panel.add(passTxt);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(150, 170, 80, 30);
        panel.add(loginBtn);

        frame.add(panel);
        frame.setVisible(true);

        // 🔐 LOGIN ACTION
        loginBtn.addActionListener(e -> {
            try {
                String username = userTxt.getText().trim();
                String enteredPassword = new String(passTxt.getPassword()).trim();

                if (username.isEmpty() || enteredPassword.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Username & Password required");
                    return;
                }

                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(
                        "SELECT password, role FROM users WHERE username=?");
                ps.setString(1, username);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    String dbPassword = rs.getString("password").trim();
                    String role = rs.getString("role");

                    // 🔍 DEBUG: show entered and DB password
                    System.out.println("Entered: '" + enteredPassword + "'");
                    System.out.println("DB:      '" + dbPassword + "'");

                    if (enteredPassword.equals(dbPassword)) {
                        Session.username = username;
                        Session.role = role;

                        PreparedStatement ps2 = con.prepareStatement(
                                "INSERT INTO login_history(username, role, status) VALUES (?,?,?)");
                        ps2.setString(1, Session.username);
                        ps2.setString(2, role);
                        ps2.setString(3, "SUCCESS");
                        ps2.executeUpdate();

                        if (role.equalsIgnoreCase("ADMIN")) {
                            AdminUI.main(null);
                        } else {
                            ViewStudentsUI.main(null);
                        }

                        frame.dispose();
                    } else {
                        logFailedLogin(con, username);
                        JOptionPane.showMessageDialog(frame, "Wrong Password");
                    }

                } else {
                    logFailedLogin(con, username);
                    JOptionPane.showMessageDialog(frame, "User not found");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
    }

    private static void logFailedLogin(Connection con, String username) {
        try {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO login_history(username, role, status) VALUES (?,?,?)");
            ps.setString(1, username);
            ps.setString(2, "UNKNOWN");
            ps.setString(3, "FAILED");
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
