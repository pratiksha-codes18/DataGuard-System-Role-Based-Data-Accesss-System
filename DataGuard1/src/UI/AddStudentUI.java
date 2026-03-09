package UI;
import Connection.DBConnection;
import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddStudentUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Add Student");
        frame.setSize(350, 250);
        frame.setLocationRelativeTo(null);
        frame.setLayout(null);

        JLabel nameLbl = new JLabel("Name:");
        nameLbl.setBounds(40, 50, 100, 25);
        JTextField nameTxt = new JTextField();
        nameTxt.setBounds(120, 50, 150, 25);

        JLabel phoneLbl = new JLabel("Phone:");
        phoneLbl.setBounds(40, 90, 100, 25);
        JTextField phoneTxt = new JTextField();
        phoneTxt.setBounds(120, 90, 150, 25);

        JButton addBtn = new JButton("Add");
        addBtn.setBounds(120, 140, 80, 30);

        frame.add(nameLbl);
        frame.add(nameTxt);
        frame.add(phoneLbl);
        frame.add(phoneTxt);
        frame.add(addBtn);

        addBtn.addActionListener(e -> {
            try {
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO students(name, phone) VALUES (?,?)");
                ps.setString(1, nameTxt.getText());
                ps.setString(2, phoneTxt.getText());
                ps.executeUpdate();

                JOptionPane.showMessageDialog(frame, "Student Added");
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        frame.setVisible(true);
    }
}

