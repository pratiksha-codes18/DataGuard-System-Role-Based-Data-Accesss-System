package UI;

import Connection.DBConnection;
import Session.Session;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewStudentsUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Students List");
        frame.setSize(500, 300);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        String[] columns = {"ID", "Name", "Phone"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");

            while (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                String phone = rs.getString("phone");

                // 🔐 Role-based masking
                if (!Session.role.equalsIgnoreCase("ADMIN")) {
                    phone = maskPhone(phone);
                }

                model.addRow(new Object[]{id, name, phone});
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Error loading student data");
        }

        frame.add(new JScrollPane(table));
        frame.setVisible(true);
    }

    // 📱 Mask phone number for STAFF / STUDENT
    private static String maskPhone(String phone) {

        if (phone == null || phone.length() < 4) {
            return "XXXX";
        }

        // Example: 9876543210 → 98******10
        return phone.substring(0, 2)
                + "******"
                + phone.substring(phone.length() - 2);
    }
}
