

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.border.LineBorder;
import java.awt.Color;

import java.awt.Component;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JPasswordField;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Login extends JFrame {

	private JPanel contentPane;
	private JTextField username;
	private JPasswordField password;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Login frame = new Login();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Login() {
		
		Database db = new Database();
		String result = db.Connectdb();
		System.out.println(result);
		
		setResizable(false);
		setTitle("Login");
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1599, 1016);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(172, 228, 255));
		panel.setBorder(new EmptyBorder(0, 0, 0, 0));
		panel.setBounds(456, 186, 320, 460);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("Username:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setBounds(10, 271, 96, 18);
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Password:");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_2.setBounds(10, 335, 96, 18);
		panel.add(lblNewLabel_2);
		
		username = new JTextField();
		username.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent evt) {
				
				if (Character.isAlphabetic(evt.getKeyChar())  || evt.getKeyCode()==46 || evt.getKeyCode()==32 || evt.getKeyCode() == evt.VK_BACK_SPACE)
				   {   
					username.setEditable(true);    
				   }
				else 
				   {
					username.setEditable(false);
				}
			}
		});
		username.setFont(new Font("Tahoma", Font.PLAIN, 20));
		username.setBounds(116, 268, 174, 30);
		panel.add(username);
		username.setColumns(10);
		
		JButton btnNewButton = new JButton("LOGIN");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String Username = username.getText();
				String Password = password.getText();
				
				try
				{
					if(Username.equals("sakshi") || Password.equals("2704"))
					{
						JOptionPane.showMessageDialog(null,"Login Success");
						Home_Page obj = new Home_Page();
						obj.setVisible(true);
					}
					else
					{
						JOptionPane.showMessageDialog(null,"Login Failed");
						
						
					}
					
				}
				catch(Exception ex)
				{
					System.out.println(ex.toString());
				}
				
				
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton.setBounds(29, 388, 261, 35);
		panel.add(btnNewButton);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setBounds(51, 48, 220, 190);
		panel.add(lblNewLabel);
		lblNewLabel.setIcon(new ImageIcon("C:\\project\\images\\login.jpg"));
		
		JButton btnNewButton_1 = new JButton("Exit");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Home_Page obj = new Home_Page();
				obj.setVisible(true);
			}
		});
		btnNewButton_1.setIcon(new ImageIcon("C:\\project\\images\\exit.jpg"));
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton_1.setBackground(new Color(240, 240, 240));
		btnNewButton_1.setBounds(187, 10, 103, 28);
		panel.add(btnNewButton_1);
		
		password = new JPasswordField();
		password.setBounds(116, 324, 169, 30);
		panel.add(password);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setBounds(425, 139, 768, 547);
		contentPane.add(lblNewLabel_3);
		lblNewLabel_3.setBackground(new Color(0, 255, 255));
		lblNewLabel_3.setIcon(new ImageIcon("C:\\project\\images\\login1.jpg"));
	}
}
