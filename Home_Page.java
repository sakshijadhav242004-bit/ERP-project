

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Font;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Home_Page extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Home_Page frame = new Home_Page();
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
	public Home_Page() {
		
		Database db = new Database();
		String result = db.Connectdb();
		System.out.println(result);
		
		setResizable(false);
		setTitle("Home_Page");
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(0, 0, 1599, 949);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(223, 253, 251));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBounds(59, 10, 1445, 825);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(Color.GRAY);
		panel_1.setBounds(0, 0, 274, 825);
		panel.add(panel_1);
		panel_1.setLayout(null);
		
		JButton btnNewButton_2 = new JButton("Products");
		btnNewButton_2.setBounds(33, 277, 202, 47);
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Add_Product obj = new Add_Product();
				obj.setVisible(true);
				Home_Page.this.dispose();
			}
		});
		btnNewButton_2.setFont(new Font("Tahoma", Font.BOLD, 25));
		panel_1.add(btnNewButton_2);
		
		JButton btnNewButton_3 = new JButton("Supplier");
		btnNewButton_3.setBounds(33, 470, 202, 47);
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Supplier_Details obj = new Supplier_Details();
				obj.setVisible(true);
				Home_Page.this.dispose();
			}
		});
		btnNewButton_3.setFont(new Font("Tahoma", Font.BOLD, 25));
		panel_1.add(btnNewButton_3);
		
		JButton btnNewButton_4 = new JButton("Employee");
		btnNewButton_4.setBounds(33, 540, 202, 47);
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Employee_Details obj = new Employee_Details();
				obj.setVisible(true);
				Home_Page.this.dispose();
			}
		});
		btnNewButton_4.setFont(new Font("Tahoma", Font.BOLD, 25));
		panel_1.add(btnNewButton_4);
		
		JButton btnNewButton_5 = new JButton("Customer");
		btnNewButton_5.setBounds(33, 609, 202, 47);
		btnNewButton_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Customer_Details obj = new Customer_Details();
				obj.setVisible(true);
				Home_Page.this.dispose();
			}
		});
		btnNewButton_5.setFont(new Font("Tahoma", Font.BOLD, 25));
		panel_1.add(btnNewButton_5);
		
		JButton btnNewButton_6 = new JButton("Logout");
		btnNewButton_6.setBounds(33, 752, 202, 47);
		btnNewButton_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Login obj = new Login();
				obj.setVisible(true);
				Home_Page.this.dispose();
			}
		});
		btnNewButton_6.setFont(new Font("Tahoma", Font.BOLD, 25));
		panel_1.add(btnNewButton_6);
		
		JButton btnNewButton_7 = new JButton("Purchase");
		btnNewButton_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Purchase_Details obj = new Purchase_Details();
				obj.setVisible(true);
				Home_Page.this.dispose();
			}
		});
		btnNewButton_7.setBounds(33, 407, 202, 47);
		btnNewButton_7.setFont(new Font("Tahoma", Font.BOLD, 25));
		panel_1.add(btnNewButton_7);
		
		JButton btnNewButton_8 = new JButton("Billing");
		btnNewButton_8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Billing_Form obj = new Billing_Form();
				obj.setVisible(true);
				Home_Page.this.dispose();
				
			}
		});
		btnNewButton_8.setBounds(33, 682, 202, 47);
		btnNewButton_8.setFont(new Font("Tahoma", Font.BOLD, 25));
		panel_1.add(btnNewButton_8);
		
		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setIcon(new ImageIcon("C:\\project\\images\\l.jpg"));
		lblNewLabel_1.setBounds(33, 54, 202, 186);
		panel_1.add(lblNewLabel_1);
		
		JButton btnNewButton = new JButton("Stock ");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Stock_Details obj = new Stock_Details();
				obj.setVisible(true);
				Home_Page.this.dispose();
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 25));
		btnNewButton.setBounds(33, 339, 202, 47);
		panel_1.add(btnNewButton);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("C:\\project\\images\\home.jpg"));
		lblNewLabel.setBounds(274, 56, 1171, 769);
		panel.add(lblNewLabel);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(Color.GRAY);
		panel_2.setBounds(274, 0, 1171, 57);
		panel.add(panel_2);
		
		JLabel lblNewLabel_2 = new JLabel("ERP For Retail Market ");
		panel_2.add(lblNewLabel_2);
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_2.setBackground(Color.LIGHT_GRAY);
		lblNewLabel_2.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 45));
	}
}
