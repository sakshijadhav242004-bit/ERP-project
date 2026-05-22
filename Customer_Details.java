

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JButton;

import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.awt.event.ActionEvent;
import javax.swing.border.LineBorder;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Customer_Details extends JFrame {

	private JPanel contentPane;
	private JTextField customer_id;
	private JTextField email;
	private JTextField contact_no;
	private JTextField customer_name;
	private JTextField address;
    
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Customer_Details frame = new Customer_Details();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	
		
	public void auto_id()
	{
		String var = "";
		int count = 1;
	
	try
      {
		  Connection cn = null;
		  Statement st = null;
		  
		    
          Class.forName("com.mysql.jdbc.Driver");
          cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
          st=cn.createStatement();
          String sql = "select * from customer_details "; 
          st=cn.prepareStatement(sql);
          ResultSet rs=st.executeQuery(sql);
          while(rs.next())
          {
        	  count = Integer.parseInt(rs.getString("customer_id"));
              count++;
              
          }
          var = String.valueOf(count);
          customer_id.setText(String.valueOf(count));
          
          
      }
      catch (Exception ex)
      {
    	  System.out.println(ex.toString());
          
      }
	}

	/**
	 * Create the frame.
	 */
	public Customer_Details() {
		
		Database db = new Database();
		String result = db.Connectdb();
		System.out.println(result);
		
		setResizable(false);
		setTitle("Customer Details");
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1598, 878);
		contentPane = new JPanel();
		contentPane.setBackground(Color.GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBorder(new LineBorder(Color.DARK_GRAY, 3));
		panel.setBackground(Color.LIGHT_GRAY);
		panel.setBounds(327, 117, 1011, 613);
		contentPane.add(panel);
		panel.setLayout(null);
		
		customer_id = new JTextField();
		customer_id.setFont(new Font("Tahoma", Font.PLAIN, 20));
		customer_id.setBackground(new Color(255, 255, 255));
		customer_id.setBounds(566, 121, 145, 39);
		panel.add(customer_id);
		customer_id.setColumns(10);
		
		JLabel lblNewLabel = new JLabel("Customer ID:");
		lblNewLabel.setForeground(new Color(64, 0, 64));
		lblNewLabel.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel.setBounds(379, 121, 136, 40);
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Address:");
		lblNewLabel_1.setForeground(new Color(64, 0, 64));
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_1.setBounds(379, 243, 136, 39);
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("City:");
		lblNewLabel_2.setForeground(new Color(64, 0, 64));
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_2.setBounds(581, 302, 66, 21);
		panel.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("State:");
		lblNewLabel_3.setForeground(new Color(64, 0, 64));
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_3.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_3.setBounds(581, 355, 72, 24);
		panel.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Email:");
		lblNewLabel_4.setForeground(new Color(64, 0, 64));
		lblNewLabel_4.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_4.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_4.setBounds(396, 406, 119, 24);
		panel.add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("Contact No.:");
		lblNewLabel_5.setForeground(new Color(64, 0, 64));
		lblNewLabel_5.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_5.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_5.setBounds(396, 460, 119, 24);
		panel.add(lblNewLabel_5);
		
		email = new JTextField();
		email.setFont(new Font("Tahoma", Font.PLAIN, 20));
		email.setBounds(565, 400, 320, 30);
		panel.add(email);
		email.setColumns(10);
		
		contact_no = new JTextField();
		contact_no.setFont(new Font("Tahoma", Font.PLAIN, 20));
		contact_no.setBounds(565, 454, 320, 30);
		panel.add(contact_no);
		contact_no.setColumns(10);
		
		JButton btnNewButton = new JButton("DELETE");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try
				{
					String sql = "delete from customer_details where customer_id = '"+customer_id.getText()+"' ";
					String result = db.delete(sql);
					JOptionPane.showMessageDialog(null, result);
				}
				catch(Exception ex)
				{
					System.out.println(ex.toString());
				}
			}
		});
		btnNewButton.setForeground(new Color(255, 255, 255));
		btnNewButton.setBackground(new Color(128, 128, 128));
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton.setBounds(430, 527, 145, 39);
		panel.add(btnNewButton);
		
		
		
		JComboBox Select_City = new JComboBox();
		Select_City.setFont(new Font("Tahoma", Font.PLAIN, 16));
		Select_City.setModel(new DefaultComboBoxModel(new String[] {"Select city", "Islampur", "Sangli", "Karad", "Satara", "Walwa", "pune", "mumbai", "Tambve", "Kolhapur", "Miraj", "Kasegon", "Ichlkarnji"}));
		Select_City.setBounds(727, 298, 158, 30);
		panel.add(Select_City);
		
		JComboBox Select_State = new JComboBox();
		Select_State.setFont(new Font("Tahoma", Font.PLAIN, 16));
		Select_State.setModel(new DefaultComboBoxModel(new String[] {"Select State", "Maharashtra", "Karnatak", "Goa"}));
		Select_State.setBounds(727, 349, 158, 30);
		panel.add(Select_State);
		
		customer_name = new JTextField();
		customer_name.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent evt) {
				if (Character.isAlphabetic(evt.getKeyChar())  || evt.getKeyCode()==46 || evt.getKeyCode()==32 || evt.getKeyCode() == evt.VK_BACK_SPACE)
				 {
					customer_name.setEditable(true);
				        
				    }
				 else 
				{
					 customer_name.setEditable(false);
				       
				    }
			}
		});
		customer_name.setFont(new Font("Tahoma", Font.PLAIN, 20));
		customer_name.setBounds(565, 184, 320, 30);
		panel.add(customer_name);
		customer_name.setColumns(10);
		
		JLabel lblNewLabel_7 = new JLabel("Customer Name:");
		lblNewLabel_7.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_7.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_7.setForeground(new Color(64, 0, 64));
		lblNewLabel_7.setBounds(379, 181, 136, 39);
		panel.add(lblNewLabel_7);
		
		address = new JTextField();
		address.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent evt) {
				if (Character.isAlphabetic(evt.getKeyChar())  || evt.getKeyCode()==46 || evt.getKeyCode()==32 || evt.getKeyCode() == evt.VK_BACK_SPACE)
				 {
					address.setEditable(true);
				        
				    }
				 else 
				{
					 address.setEditable(false);
				       
				    }
			}
		});
		address.setFont(new Font("Tahoma", Font.PLAIN, 20));
		address.setBounds(565, 246, 320, 30);
		panel.add(address);
		address.setColumns(10);
		
		JButton btnNewButton_3 = new JButton("ADD");
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try
				{
					String sql = "insert into customer_details (customer_id, customer_name, address, email, contact_no, city, state) values('"+customer_id.getText()+"' , '"+customer_name.getText()+"' , '"+address.getText()+"' , '"+email.getText()+"' , '"+contact_no.getText()+"' , '"+Select_City.getSelectedItem()+"' , '"+Select_State.getSelectedItem()+"' )";
					String result = db.Insert(sql);
					JOptionPane.showMessageDialog(null, result);
				} 
				catch(Exception ex)
				{
					System.out.println(ex.toString());
				}
				
				
			}
		});
		btnNewButton_3.setForeground(new Color(255, 255, 255));
		btnNewButton_3.setBackground(new Color(128, 128, 128));
		btnNewButton_3.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_3.setBounds(58, 527, 145, 39);
		panel.add(btnNewButton_3);
		
		JButton btnNewButton_4 = new JButton("UPDATE");
		btnNewButton_4.setForeground(new Color(255, 255, 255));
		btnNewButton_4.setBackground(new Color(128, 128, 128));
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try
				{
					String sql = "update customer_details set customer_id ='"+customer_id.getText()+"' , customer_name ='"+customer_name.getText()+"' , address ='"+address.getText()+"' , email ='"+email.getText()+"' , contact_no ='"+contact_no.getText()+"', city='"+Select_City.getSelectedItem()+"' , state='"+Select_State.getSelectedItem()+"' where customer_id = '"+customer_id.getText()+"' ";
					String result = db.update(sql);
					JOptionPane.showMessageDialog(null, result);
					
				} 
				catch(Exception ex)
				{
					System.out.println(ex.toString());
				}
			}
		});
		btnNewButton_4.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_4.setBounds(243, 526, 145, 40);
		panel.add(btnNewButton_4);
		
		JLabel lblNewLabel_6 = new JLabel("Customer Details");
		lblNewLabel_6.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_6.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblNewLabel_6.setBounds(318, 38, 244, 39);
		panel.add(lblNewLabel_6);
		
		JButton btnNewButton_6 = new JButton("VIEW");
		btnNewButton_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				View_Customer_Details obj = new View_Customer_Details();
				obj.setVisible(true);
			}
		});
		btnNewButton_6.setForeground(new Color(255, 255, 255));
		btnNewButton_6.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_6.setBackground(new Color(128, 128, 128));
		btnNewButton_6.setBounds(804, 527, 145, 39);
		panel.add(btnNewButton_6);
		
		JLabel lblNewLabel_8 = new JLabel("");
		lblNewLabel_8.setIcon(new ImageIcon("C:\\project\\images\\customer1.jpg"));
		lblNewLabel_8.setBounds(76, 121, 192, 207);
		panel.add(lblNewLabel_8);
		
		JButton btnNewButton_1 = new JButton("Exit");
		btnNewButton_1.setIcon(new ImageIcon("C:\\project\\images\\exit.jpg"));
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 17));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Home_Page obj = new Home_Page();
				obj.setVisible(true);
				
			}
		});
		btnNewButton_1.setBounds(857, 38, 119, 39);
		panel.add(btnNewButton_1);
		
		JButton btnNewButton_5 = new JButton("CLEAR");
		btnNewButton_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				customer_id.setText("");
				customer_name.setText("");
				address.setText("");
				email.setText("");
				contact_no.setText("");	
				Select_City.setSelectedItem("Select city");
				Select_State.setSelectedItem("Select State");

				auto_id();

				
			}
		});
		btnNewButton_5.setForeground(Color.WHITE);
		btnNewButton_5.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_5.setBackground(new Color(128, 128, 128));
		btnNewButton_5.setBounds(619, 527, 145, 39);
		panel.add(btnNewButton_5);
		
		JButton btnNewButton_1_1 = new JButton("Search");
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String Customer_id = customer_id.getText();
				
				try
				{
					  Connection cn = null;
					  Statement st = null;
					  
					    
				    Class.forName("com.mysql.jdbc.Driver");
				    cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
				    st=cn.createStatement();
				    String sql = "select * from customer_details where customer_id = '"+Customer_id+"' "; 
				    ResultSet rs=st.executeQuery(sql);
				    while(rs.next())
				    {
				        customer_name.setText(rs.getString("customer_name"));
				        address.setText(rs.getString("address"));
				        email.setText(rs.getString("email"));
				        contact_no.setText(rs.getString("contact_no"));
				        Select_City.setSelectedItem(rs.getObject("city"));
				        Select_State.setSelectedItem(rs.getObject("state"));
				        
				        
				    }
				    
				}
				catch (Exception ex)
				{
					  System.out.println(ex.toString());
				    
				}
			}
		});
		btnNewButton_1_1.setIcon(new ImageIcon("C:\\project\\images\\s.png"));
		btnNewButton_1_1.setFont(new Font("Tahoma", Font.BOLD, 17));
		btnNewButton_1_1.setBounds(731, 122, 144, 39);
		panel.add(btnNewButton_1_1);
		
		auto_id();
	}
}

