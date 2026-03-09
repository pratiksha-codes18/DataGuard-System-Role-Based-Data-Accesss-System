package UI;

import Connection.DBConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class LoginHistoryUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Login History");
        frame.setSize(600, 300);
        frame.setLocationRelativeTo(null);

        String[] cols = {"Username", "Role", "Time", "Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT * FROM login_history ORDER BY login_time DESC");

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getString("username"),
                        rs.getString("role"),
                        rs.getTimestamp("login_time"),
                        rs.getString("status")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        frame.add(new JScrollPane(table));
        frame.setVisible(true);
    }
}
