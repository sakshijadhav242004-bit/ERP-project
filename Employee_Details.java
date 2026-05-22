

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JRadioButton;

import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.awt.event.ActionEvent;

import javax.swing.AbstractButton;
import javax.swing.DefaultComboBoxModel;
import javax.swing.border.LineBorder;
import javax.swing.JScrollPane;
import com.toedter.calendar.JDateChooser;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Employee_Details extends JFrame {

	private JPanel contentPane;
	private JTextField employee_id;
	private JTextField contact_no;
	private JTextField email;
	private JTextField address;
	private JTextField payment;
	private JTextField employee_name;
	private JTextField qualification;
	protected AbstractButton male;
	protected String joining_date;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Employee_Details frame = new Employee_Details();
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
          String sql = "select * from employee_details "; 
          st=cn.prepareStatement(sql);
          ResultSet rs=st.executeQuery(sql);
          while(rs.next())
          {
        	  
              count = Integer.parseInt(rs.getString("employee_id"));
              count++;
              
          }
          var = String.valueOf(count);
          employee_id.setText(String.valueOf(count));
          
      }
      catch (Exception ex)
      {
    	  System.out.println(ex.toString());
          
      }
	}
	
	/**
	 * Create the frame.
	 */
	public Employee_Details() {
		
		Database db = new Database();
		String result = db.Connectdb();
		System.out.println(result);
		
		setResizable(false);
		setTitle("Employee Details");
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1588, 878);
		contentPane = new JPanel();
		contentPane.setBackground(Color.GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBorder(new LineBorder(Color.DARK_GRAY, 3));
		panel.setBackground(Color.LIGHT_GRAY);
		panel.setBounds(280, 52, 981, 735);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Employee Name:");
		lblNewLabel.setForeground(new Color(64, 0, 64));
		lblNewLabel.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel.setBounds(361, 148, 156, 35);
		panel.add(lblNewLabel);
		
		employee_id = new JTextField();
		employee_id.setFont(new Font("Tahoma", Font.PLAIN, 20));
		employee_id.setBounds(570, 106, 103, 35);
		panel.add(employee_id);
		employee_id.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Address:");
		lblNewLabel_1.setForeground(new Color(64, 0, 64));
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_1.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_1.setBounds(371, 196, 142, 23);
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("City:");
		lblNewLabel_2.setForeground(new Color(64, 0, 64));
		lblNewLabel_2.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_2.setBounds(430, 243, 85, 25);
		panel.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("State:");
		lblNewLabel_3.setForeground(new Color(64, 0, 64));
		lblNewLabel_3.setBackground(new Color(240, 240, 240));
		lblNewLabel_3.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_3.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_3.setBounds(456, 288, 60, 35);
		panel.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Email:");
		lblNewLabel_4.setForeground(new Color(64, 0, 64));
		lblNewLabel_4.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_4.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_4.setBounds(390, 386, 127, 23);
		panel.add(lblNewLabel_4);
		
		contact_no = new JTextField();
		contact_no.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				
				
			}
		});
		contact_no.setFont(new Font("Tahoma", Font.PLAIN, 20));
		contact_no.setBounds(570, 428, 305, 30);
		panel.add(contact_no);
		contact_no.setColumns(10);
		
		JButton btnNewButton = new JButton("Delete");
		btnNewButton.setForeground(new Color(255, 255, 255));
		btnNewButton.setBackground(new Color(128, 128, 128));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try
				{
					String sql = "delete from add_product where employee_details = '"+employee_id.getText()+"' ";
					String result = db.delete(sql);
					JOptionPane.showMessageDialog(null, result);
					
				}
				catch(Exception ex)
				{
					System.out.println(ex.toString());
				}
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton.setBounds(445, 661, 142, 39);
		panel.add(btnNewButton);
		
		JLabel lblNewLabel_5 = new JLabel("Contact No:");
		lblNewLabel_5.setForeground(new Color(64, 0, 64));
		lblNewLabel_5.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_5.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_5.setBounds(375, 433, 142, 23);
		panel.add(lblNewLabel_5);
		
		email = new JTextField();
		email.setFont(new Font("Tahoma", Font.PLAIN, 20));
		email.setBounds(570, 381, 305, 28);
		panel.add(email);
		email.setColumns(10);
		
		JLabel lblNewLabel_6 = new JLabel("Gender:");
		lblNewLabel_6.setForeground(new Color(64, 0, 64));
		lblNewLabel_6.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_6.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_6.setBounds(390, 340, 127, 23);
		panel.add(lblNewLabel_6);
		
		
		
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
		address.setBounds(570, 192, 305, 32);
		panel.add(address);
		address.setColumns(10);
		
		JComboBox Select_City = new JComboBox();
		Select_City.setFont(new Font("Tahoma", Font.PLAIN, 16));
		Select_City.setModel(new DefaultComboBoxModel(new String[] {"Select City", "Islampur", "Sangli", "Satara", "Karad", "Kolhapur", "Pune" ,"Mumbai" ,"Nashik"}));
		Select_City.setBounds(570, 238, 171, 36);
		panel.add(Select_City);
		
		JComboBox Select_State = new JComboBox();
		Select_State.setFont(new Font("Tahoma", Font.PLAIN, 16));
		Select_State.setModel(new DefaultComboBoxModel(new String[] {"Select State", "Andhra Pradesh", "Arunachal Pradesh", "Assam", "Bihar", "Chhattisgarh", "Goa", "Gujarat", "Haryana", "Himachal Pradesh", "Jammu and Kashmir", "Jharkhand", "Karnataka", "Kerala", "Ladakh", "Lakshadweep", "Madhya Pradesh", "Maharashtra", "Manipur", "Meghalaya", "Mizoram", "Nagaland", "Odisha", "Punjab", "Rajasthan", "Sikkim", "Tamil Nadu", "Telangana", "Tripura", "Uttar Pradesh", "Uttarakhand" }));
		Select_State.setBounds(570, 287, 171, 35);
		panel.add(Select_State);
		
		JLabel lblNewLabel_8 = new JLabel("Payment:");
		lblNewLabel_8.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_8.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_8.setForeground(new Color(64, 0, 64));
		lblNewLabel_8.setBounds(390, 589, 127, 23);
		panel.add(lblNewLabel_8);
		
		payment = new JTextField();
		payment.setFont(new Font("Tahoma", Font.PLAIN, 20));
		payment.setBounds(570, 585, 305, 32);
		panel.add(payment);
		payment.setColumns(10);
		
		JLabel lblNewLabel_9 = new JLabel("Employee ID:");
		lblNewLabel_9.setForeground(new Color(64, 0, 64));
		lblNewLabel_9.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_9.setBackground(new Color(240, 240, 240));
		lblNewLabel_9.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_9.setBounds(375, 106, 139, 23);
		panel.add(lblNewLabel_9);
		
		employee_name = new JTextField();
		employee_name.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent evt) {
				if (Character.isAlphabetic(evt.getKeyChar())  || evt.getKeyCode()==46 || evt.getKeyCode()==32 || evt.getKeyCode() == evt.VK_BACK_SPACE)
				 {
					employee_name.setEditable(true);
				        
				    }
				 else 
				{
					 employee_name.setEditable(false);
				       
				    }
				
			}
		});
		employee_name.setFont(new Font("Tahoma", Font.PLAIN, 20));
		employee_name.setBounds(570, 151, 305, 32);
		panel.add(employee_name);
		employee_name.setColumns(10);
		
		JLabel lblNewLabel_7 = new JLabel("Employee Details");
		lblNewLabel_7.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_7.setFont(new Font("Tahoma", Font.BOLD, 30));
		lblNewLabel_7.setBounds(375, 34, 277, 38);
		panel.add(lblNewLabel_7);
		
		JButton btnNewButton_6 = new JButton("VIEW");
		btnNewButton_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				View_Employee_Details obj = new View_Employee_Details();
				obj.setVisible(true);
			}
		});
		btnNewButton_6.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_6.setForeground(new Color(255, 255, 255));
		btnNewButton_6.setBackground(new Color(128, 128, 128));
		btnNewButton_6.setBounds(801, 659, 142, 39);
		panel.add(btnNewButton_6);
		
		JLabel lblNewLabel_10 = new JLabel("Qualification:");
		lblNewLabel_10.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_10.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_10.setBounds(361, 485, 156, 23);
		panel.add(lblNewLabel_10);
		
		JLabel lblNewLabel_11 = new JLabel("Joining Date:");
		lblNewLabel_11.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_11.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_11.setBounds(375, 540, 142, 23);
		panel.add(lblNewLabel_11);
		
		qualification = new JTextField();
		qualification.setFont(new Font("Tahoma", Font.PLAIN, 20));
		qualification.setBounds(570, 480, 305, 32);
		panel.add(qualification);
		qualification.setColumns(10);
		
		JLabel lblNewLabel_12 = new JLabel("");
		lblNewLabel_12.setIcon(new ImageIcon("C:\\project\\images\\customer.jpg"));
		lblNewLabel_12.setBounds(93, 116, 200, 207);
		panel.add(lblNewLabel_12);
		
		JButton btnNewButton_7 = new JButton("Salary");
		btnNewButton_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Employee_Salary obj = new Employee_Salary();
				obj.setVisible(true);
			}
		});
		btnNewButton_7.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_7.setBounds(93, 374, 200, 46);
		panel.add(btnNewButton_7);
		
		JButton btnNewButton_1 = new JButton("Exit");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Home_Page obj = new Home_Page();
				obj.setVisible(true);
			}
		});
		btnNewButton_1.setIcon(new ImageIcon("C:\\project\\images\\exit.jpg"));
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton_1.setBounds(840, 44, 103, 35);
		panel.add(btnNewButton_1);
		
		JDateChooser date = new JDateChooser();
		date.setBounds(570, 528, 305, 35);
		panel.add(date);
		
		JButton btnNewButton_3 = new JButton("UPDATE");
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Date c_date = date.getDate();
				SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
				String date1 = formatter.format(c_date);
				try
				{
					String sql = "update employee_details set employee_id ='"+employee_id.getText()+"' , employee_name ='"+employee_name.getText()+"' , address ='"+address.getText()+"' , email='"+email.getText()+"' , contact_no ='"+contact_no.getText()+"' , payment ='"+payment.getText()+"' , city='"+Select_City.getSelectedItem()+"' , state='"+Select_State.getSelectedItem() +"' , qualification ='"+qualification.getText()+"' , joining_date ='"+date1+"'  where employee_id = '"+employee_id.getText()+"' ";
					String result = db.update(sql);
					JOptionPane.showMessageDialog(null, result);
					
				} 
				catch(Exception ex)
				{
					System.out.println(ex.toString());
				}

			}
			
			
		});
		btnNewButton_3.setForeground(Color.WHITE);
		btnNewButton_3.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_3.setBackground(new Color(128, 128, 128));
		btnNewButton_3.setBounds(237, 661, 142, 39);
		panel.add(btnNewButton_3);
		
		JButton btnNewButton_5 = new JButton("CLEAR");
		btnNewButton_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				employee_id.setText("");
				employee_name.setText("");
				address.setText("");
				email.setText("");
				contact_no.setText("");
				payment.setText("");
				qualification.setText("");
				date.setDate(null);
				Select_City.setSelectedItem("Select City");
				Select_State.setSelectedItem("Select State");
				auto_id();

				
			}
		});
		btnNewButton_5.setForeground(Color.WHITE);
		btnNewButton_5.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton_5.setBackground(new Color(128, 128, 128));
		btnNewButton_5.setBounds(630, 661, 121, 39);
		panel.add(btnNewButton_5);
		
		JRadioButton rdbtnNewRadioButton = new JRadioButton("Male");
		rdbtnNewRadioButton.setFont(new Font("Tahoma", Font.PLAIN, 18));
		rdbtnNewRadioButton.setBounds(570, 338, 139, 35);
		panel.add(rdbtnNewRadioButton);
		
		JRadioButton rdbtnNewRadioButton_1 = new JRadioButton("Female");
		rdbtnNewRadioButton_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		rdbtnNewRadioButton_1.setBounds(730, 336, 145, 32);
		panel.add(rdbtnNewRadioButton_1);
		
		JButton btnNewButton_1_1 = new JButton("Search");
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String Employee_id = employee_id.getText();

				try

				  {
					  Connection cn = null;
					  Statement st = null;
					  
					    
				      Class.forName("com.mysql.jdbc.Driver");
				      cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
				      st=cn.createStatement();
				      String sql = "select * from employee_details where employee_id = '"+Employee_id+"' "; 
				      ResultSet rs=st.executeQuery(sql);
				      while(rs.next())
				      {
				    	  
				          employee_name.setText(rs.getString("employee_name"));
				          address.setText(rs.getString("address"));
				          email.setText(rs.getString("email"));
				          contact_no.setText(rs.getString("contact_no"));
				          payment.setText(rs.getString("payment"));
				          qualification.setText(rs.getString("qualification"));
				          //date.setDate(rs.getString("joining_date"));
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
		btnNewButton_1_1.setBounds(690, 106, 148, 35);
		panel.add(btnNewButton_1_1);
		
		JButton btnNewButton_2 = new JButton("ADD");
		btnNewButton_2.setBackground(new Color(128, 128, 128));
		btnNewButton_2.setForeground(new Color(255, 255, 255));
		btnNewButton_2.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String gender;
				if(rdbtnNewRadioButton.isSelected()==true) {
					gender = "male";
				}
				else {
					gender = "female";
				}
				 
				Date c_date = date.getDate();
				SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
				String date1 = formatter.format(c_date);
				try
				{
					String sql = "insert into employee_details (employee_id, employee_name, address, email, contact_no, payment, city, state, qualification, joining_date ) values('"+employee_id.getText()+"' , '"+employee_name.getText()+"' , '"+address.getText()+"' , '"+email.getText()+"' , '"+contact_no.getText()+"' , '"+payment.getText()+"' ,  '"+Select_City.getSelectedItem()+"' , '"+Select_State.getSelectedItem()+"' ,'"+qualification.getText()+"' , '"+date1+"'  )";
					String result = db.Insert(sql);
					JOptionPane.showMessageDialog(null, result);
					
				} 
				catch(Exception ex)
				{
					JOptionPane.showMessageDialog(null, ex.toString());
				}
			}
		});
		btnNewButton_2.setBounds(47, 661, 127, 39);
		panel.add(btnNewButton_2);
		
		auto_id();
		
	}
}



