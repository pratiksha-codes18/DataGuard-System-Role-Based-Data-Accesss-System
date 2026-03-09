package UI;
import javax.swing.*;

	public class AdminUI {

	    public static void main(String[] args) {

	        JFrame frame = new JFrame("Admin Dashboard");
	        frame.setSize(400, 300);
	        frame.setLocationRelativeTo(null);
	        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        frame.setLayout(null);

	        JButton viewBtn = new JButton("View Students");
	        viewBtn.setBounds(120, 60, 150, 30);

	        JButton addBtn = new JButton("Add Student");
	        addBtn.setBounds(120, 110, 150, 30);

	        JButton logBtn = new JButton("Login History");
	        logBtn.setBounds(120, 160, 150, 30);
	        JButton registerBtn = new JButton("Register User");
	        registerBtn.setBounds(120, 210, 150, 30);
	       
	        

	        frame.add(registerBtn);
            frame.add(viewBtn);
	        frame.add(addBtn);
	        frame.add(logBtn);

	        viewBtn.addActionListener(e -> ViewStudentsUI.main(null));
	        addBtn.addActionListener(e -> AddStudentUI.main(null));
	        logBtn.addActionListener(e -> LoginHistoryUI.main(null));
	        registerBtn.addActionListener(e -> new RegisterUI());


	        frame.setVisible(true);
	    }
	}

	

