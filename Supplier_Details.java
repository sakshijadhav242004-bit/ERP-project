

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import java.awt.Color;
import javax.swing.JTree;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JButton;

import javax.swing.JComboBox;
import javax.swing.ImageIcon;
import javax.swing.DefaultComboBoxModel;
import javax.swing.border.LineBorder;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.awt.event.ActionEvent;

public class Supplier_Details extends JFrame {

	private JPanel contentPane;
	private JTextField supplier_id;
	private JTextField contact_no;
	private JTextField company_name;
	private JTextField supplier_name;
	private JTextField zip_code;
	private JTextField email;
	private JTextField address;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Supplier_Details frame = new Supplier_Details();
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
          String sql = "select * from supplier_details "; 
          st=cn.prepareStatement(sql);
          ResultSet rs=st.executeQuery(sql);
          while(rs.next())
          {
        	  count = Integer.parseInt(rs.getString("supplier_id"));
              count++;
              
          }
          var = String.valueOf(count);
          supplier_id.setText(String.valueOf(count));
          
          
      }
      catch (Exception ex)
      {
    	  System.out.println(ex.toString());
          
      }
	}

	/**
	 * Create the frame.
	 */
	public Supplier_Details() {
		
		Database db = new Database();
		String result = db.Connectdb();
		System.out.println(result);
		
		setResizable(false);
		setTitle("Supplier Details");
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1602, 878);
		contentPane = new JPanel();
		contentPane.setBackground(Color.GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBorder(new LineBorder(new Color(0, 0, 0), 3));
		panel.setAutoscrolls(true);
		panel.setBackground(Color.LIGHT_GRAY);
		panel.setBounds(320, 122, 973, 600);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel(" Company Name:");
		lblNewLabel.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel.setBounds(10, 212, 169, 39);
		panel.add(lblNewLabel);
		
		supplier_id = new JTextField();
		supplier_id.setForeground(new Color(0, 0, 0));
		supplier_id.setFont(new Font("Tahoma", Font.PLAIN, 20));
		supplier_id.setBounds(219, 146, 114, 39);
		panel.add(supplier_id);
		supplier_id.setColumns(10);
		
		contact_no = new JTextField();
		contact_no.setForeground(new Color(0, 0, 0));
		contact_no.setFont(new Font("Tahoma", Font.PLAIN, 20));
		contact_no.setBounds(636, 211, 258, 39);
		panel.add(contact_no);
		contact_no.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Supplier Name:");
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_2.setBounds(10, 276, 169, 39);
		panel.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Supplier ID:");
		lblNewLabel_3.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_3.setBounds(10, 143, 169, 39);
		panel.add(lblNewLabel_3);
		
		company_name = new JTextField();
		company_name.setForeground(new Color(0, 0, 0));
		company_name.setFont(new Font("Tahoma", Font.PLAIN, 20));
		company_name.setBounds(219, 215, 258, 39);
		panel.add(company_name);
		company_name.setColumns(10);
		
		supplier_name = new JTextField();
		supplier_name.setForeground(new Color(0, 0, 0));
		supplier_name.setFont(new Font("Tahoma", Font.PLAIN, 20));
		supplier_name.setBounds(219, 279, 258, 39);
		panel.add(supplier_name);
		supplier_name.setColumns(10);
		
		JLabel lblNewLabel_5 = new JLabel("Email:");
		lblNewLabel_5.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_5.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_5.setBounds(494, 146, 114, 39);
		panel.add(lblNewLabel_5);
		
		zip_code = new JTextField();
		zip_code.setForeground(new Color(0, 0, 0));
		zip_code.setFont(new Font("Tahoma", Font.PLAIN, 20));
		zip_code.setBounds(219, 347, 258, 39);
		panel.add(zip_code);
		zip_code.setColumns(10);
		
		JLabel lblNewLabel_6 = new JLabel("Contact No:");
		lblNewLabel_6.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_6.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_6.setBounds(487, 212, 121, 39);
		panel.add(lblNewLabel_6);
		
		email = new JTextField();
		email.setForeground(new Color(0, 0, 0));
		email.setFont(new Font("Tahoma", Font.PLAIN, 20));
		email.setBounds(636, 146, 258, 39);
		panel.add(email);
		email.setColumns(10);
		
		JLabel lblNewLabel_7 = new JLabel("Address:");
		lblNewLabel_7.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_7.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_7.setBounds(487, 276, 121, 39);
		panel.add(lblNewLabel_7);
		
		JLabel lblNewLabel_8 = new JLabel("City:");
		lblNewLabel_8.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_8.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_8.setForeground(new Color(0, 0, 0));
		lblNewLabel_8.setBounds(553, 345, 45, 39);
		panel.add(lblNewLabel_8);
		
		JLabel lblNewLabel_9 = new JLabel("State:");
		lblNewLabel_9.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_9.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_9.setBounds(719, 349, 64, 39);
		panel.add(lblNewLabel_9);
		
		JList list = new JList();
		list.setBounds(204, 529, -33, -24);
		panel.add(list);
		
		JLabel lblNewLabel_10 = new JLabel("Zip Code:");
		lblNewLabel_10.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_10.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_10.setBounds(10, 344, 169, 39);
		panel.add(lblNewLabel_10);
		
		address = new JTextField();
		address.setForeground(new Color(0, 0, 0));
		address.setFont(new Font("Tahoma", Font.PLAIN, 20));
		address.setBounds(636, 275, 258, 39);
		panel.add(address);
		address.setColumns(10);
		
	
		
		JComboBox Select_City = new JComboBox();
		Select_City.setFont(new Font("Tahoma", Font.PLAIN, 14));
		Select_City.setModel(new DefaultComboBoxModel(new String[] {"Select City", "Islampur", "Sangli", "Satara", "Karad", "Kolhapur", "Walwa", "Shirala", "Mumbai", "Nashik"}));
		Select_City.setBounds(638, 349, 101, 39);
		panel.add(Select_City);
		
		JComboBox Select_State = new JComboBox();
		Select_State.setModel(new DefaultComboBoxModel(new String[] {"Select State", "Maharashtra", "Manipur", "Negaland", "Odisha", "Punjab", "Rajasthan", "Goa", "Karnataka", "Kerala", "Gujrat", "UP"}));
		Select_State.setFont(new Font("Tahoma", Font.PLAIN, 14));
		Select_State.setBounds(793, 349, 101, 39);
		panel.add(Select_State);
		
		JButton btnNewButton_3 = new JButton("UPDATE");
		btnNewButton_3.addActionListener(new ActionListener() {         
			public void actionPerformed(ActionEvent e) {
				try
				{
					String sql = "update supplier_details set supplier_id ='"+supplier_id.getText()+"' , company_name ='"+company_name.getText()+"' , supplier_name ='"+supplier_name.getText()+"' , zip_code ='"+zip_code.getText()+"' , email ='"+contact_no.getText()+"', email ='"+email.getText()+"',contact_no ='"+contact_no.getText()+"', address ='"+address.getText()+"', city='"+Select_City.getSelectedItem()+"' , state='"+Select_State.getSelectedItem()+"'    where supplier_id = '"+supplier_id.getText()+"' ";
					String result = db.update(sql);
					JOptionPane.showMessageDialog(null, result);
					
				} 
				catch(Exception ex)
				{
					System.out.println(ex.toString());
				}
			}
		});
		btnNewButton_3.setForeground(new Color(255, 255, 255));
		btnNewButton_3.setBackground(Color.GRAY);
		btnNewButton_3.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_3.setBounds(219, 487, 142, 40);
		panel.add(btnNewButton_3);
		
		JButton btnNewButton_4 = new JButton("DELETE");
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try
				{
					String sql = "delete from supplier_details where supplier_id = '"+supplier_id.getText()+"' ";
					String result = db.delete(sql);
					JOptionPane.showMessageDialog(null, result);
				}
				catch(Exception ex)
				{
					System.out.println(ex.toString());
				}
			}
		});
		btnNewButton_4.setForeground(new Color(255, 255, 255));
		btnNewButton_4.setBackground(Color.GRAY);
		btnNewButton_4.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_4.setBounds(420, 487, 142, 40);
		panel.add(btnNewButton_4);
		
		JLabel lblNewLabel_1 = new JLabel("Supplier Details");
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 28));
		lblNewLabel_1.setBounds(330, 48, 305, 39);
		panel.add(lblNewLabel_1);
		
		JButton btnNewButton_6 = new JButton("VIEW");
		btnNewButton_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				View_Supplier_Details obj = new View_Supplier_Details();
				obj.setVisible(true);
			}
		});
		btnNewButton_6.setForeground(new Color(255, 255, 255));
		btnNewButton_6.setBackground(Color.GRAY);
		btnNewButton_6.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_6.setBounds(796, 487, 142, 40);
		panel.add(btnNewButton_6);
		
		JButton btnNewButton_1 = new JButton("Exit");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Home_Page obj = new Home_Page();
				obj.setVisible(true);
			}
		});
		btnNewButton_1.setIcon(new ImageIcon("C:\\project\\images\\exit.jpg"));
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton_1.setBounds(793, 49, 121, 45);
		panel.add(btnNewButton_1);
		
		JButton btnNewButton_5 = new JButton("CLEAR");
		btnNewButton_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				supplier_id.setText("");
				company_name.setText("");
				supplier_name.setText("");
				zip_code.setText("");
				email.setText("");
				contact_no.setText("");
				address.setText("");
				Select_City.setSelectedItem("Select City");
				Select_State.setSelectedItem("Select State");

				auto_id();
			}
			
			
		});
		btnNewButton_5.setForeground(Color.WHITE);
		btnNewButton_5.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_5.setBackground(Color.GRAY);
		btnNewButton_5.setBounds(597, 487, 142, 40);
		panel.add(btnNewButton_5);
		
		JButton btnNewButton = new JButton("ADD");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try
				{
					String sql = "insert into supplier_details (supplier_id, company_name, supplier_name, zip_code, email, contact_no, address, city, state) values('"+supplier_id.getText()+"' , '"+company_name.getText()+"' , '"+supplier_name.getText()+"' , '"+zip_code.getText()+"' , '"+email.getText()+"' , '"+contact_no.getText()+"' , '"+address.getText()+"', '"+Select_State.getSelectedItem()+"','"+Select_State.getSelectedItem()+"')";
					String result = db.Insert(sql);
					JOptionPane.showMessageDialog(null, result);
				} 
				catch(Exception ex)
				{
					System.out.println(ex.toString());
				}

			}
		});
		btnNewButton.setForeground(Color.WHITE);
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton.setBackground(Color.GRAY);
		btnNewButton.setBounds(29, 487, 142, 40);
		panel.add(btnNewButton);
		
		JButton btnNewButton_1_1 = new JButton("Search");
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String Supplier_id = supplier_id.getText();

				try
				  {
					  Connection cn = null;
					  Statement st = null;
					  
				      Class.forName("com.mysql.jdbc.Driver");
				      cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
				      st=cn.createStatement();
				      String sql = "select * from supplier_details where supplier_id = '"+Supplier_id+"' "; 
				      ResultSet rs=st.executeQuery(sql);
				      while(rs.next())
				      {
				    	  company_name.setText(rs.getString("company_name"));
				    	  supplier_name.setText(rs.getString("supplier_name"));
				    	  zip_code.setText(rs.getString("zip_code"));
				    	  email.setText(rs.getString("email"));
				    	  contact_no.setText(rs.getString("contact_no"));	
				    	  address.setText(rs.getString("address"));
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
		btnNewButton_1_1.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton_1_1.setBounds(343, 146, 133, 39);
		panel.add(btnNewButton_1_1);
		
        auto_id();
	}
}



