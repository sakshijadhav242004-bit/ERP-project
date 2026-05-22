import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.awt.event.ActionEvent;
import javax.swing.border.LineBorder;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import com.toedter.calendar.JDateChooser;

public class Employee_Salary extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField employee_id;
	private JTextField employee_name;
	private JTextField pay_no;
	private JTextField salary;
	private JTextField absent_days;
	private JTextField present_days;
	private JTextField deduct_amount;
	private JTextField net_salary;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Employee_Salary frame = new Employee_Salary();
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
          String sql = "select * from employee_salary "; 
          st=cn.prepareStatement(sql);
          ResultSet rs=st.executeQuery(sql);
          while(rs.next())
          {
        	  count = Integer.parseInt(rs.getString("pay_no"));
              count++;
              
          }
          var = String.valueOf(count);
          pay_no.setText(String.valueOf(count));
          
          
      }
      catch (Exception ex)
      {
    	  System.out.println(ex.toString());
          
      }
	}

	/**
	 * Create the frame.
	 */
	public Employee_Salary() {
		Database db = new Database();
		String result = db.Connectdb();
		System.out.println(result);
		
		setResizable(false);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1892, 1081);
		contentPane = new JPanel();
		contentPane.setBackground(Color.GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(Color.LIGHT_GRAY);
		panel.setBorder(new LineBorder(Color.BLACK, 3));
		panel.setBounds(240, 76, 982, 713);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Employee_ID:");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel.setBounds(399, 146, 160, 25);
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Employee Name:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_1.setBounds(399, 197, 160, 25);
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Pay No:");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_2.setBounds(399, 83, 160, 25);
		panel.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Salary:");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_3.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_3.setBounds(399, 248, 160, 25);
		panel.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Pay Date:");
		lblNewLabel_4.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_4.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_4.setBounds(399, 301, 160, 25);
		panel.add(lblNewLabel_4);
		
		employee_id = new JTextField();
		employee_id.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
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
		                  salary.setText(rs.getString("payment"));
		                 
		                  
		              }
		              
		          }
		          catch (Exception ex)
		          {
		        	  System.out.println(ex.toString());
		              
		          }
				
				
			}
		});
		employee_id.setFont(new Font("Tahoma", Font.PLAIN, 18));
		employee_id.setBounds(614, 142, 98, 28);
		panel.add(employee_id);
		employee_id.setColumns(10);
		
		employee_name = new JTextField();
		employee_name.setFont(new Font("Tahoma", Font.PLAIN, 17));
		employee_name.setBounds(614, 195, 233, 29);
		panel.add(employee_name);
		employee_name.setColumns(10);
		
		pay_no = new JTextField();
		pay_no.setFont(new Font("Tahoma", Font.PLAIN, 18));
		pay_no.setBounds(614, 84, 84, 28);
		panel.add(pay_no);
		pay_no.setColumns(10);
		
		salary = new JTextField();
		salary.setFont(new Font("Tahoma", Font.PLAIN, 18));
		salary.setBounds(614, 250, 233, 28);
		panel.add(salary);
		salary.setColumns(10);
		
		absent_days = new JTextField();
		absent_days.setFont(new Font("Tahoma", Font.PLAIN, 18));
		absent_days.setBounds(614, 358, 233, 28);
		panel.add(absent_days);
		absent_days.setColumns(10);
		
		present_days = new JTextField();
		present_days.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				Integer salary1 = Integer.parseInt(salary.getText());
				Integer present_days1 = Integer.parseInt(present_days.getText());
				
				Integer abs_day = 26 - present_days1;
				
				absent_days.setText(String.valueOf(abs_day));
				
				Integer deduct_amt = 0;
				if(abs_day != 0)
				{
					deduct_amt =500* abs_day;
				}
				else
				{
					deduct_amt = 0;
				}
				deduct_amount.setText(String.valueOf(deduct_amt));
				
				Integer total_sal = salary1 - deduct_amt;
				
				net_salary.setText(String.valueOf(total_sal));
				
			}
		});
		present_days.setFont(new Font("Tahoma", Font.PLAIN, 18));
		present_days.setBounds(614, 412, 233, 27);
		panel.add(present_days);
		present_days.setColumns(10);
		
		deduct_amount = new JTextField();
		deduct_amount.setFont(new Font("Tahoma", Font.PLAIN, 18));
		deduct_amount.setBounds(614, 465, 233, 28);
		panel.add(deduct_amount);
		deduct_amount.setColumns(10);
		
		net_salary = new JTextField();
		net_salary.setFont(new Font("Tahoma", Font.PLAIN, 18));
		net_salary.setBounds(614, 515, 233, 37);
		panel.add(net_salary);
		net_salary.setColumns(10);
		
		JLabel lblNewLabel_5 = new JLabel("Present Days:");
		lblNewLabel_5.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_5.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_5.setBounds(399, 410, 160, 25);
		panel.add(lblNewLabel_5);
		
		JLabel lblNewLabel_6 = new JLabel("Deduct Amount:");
		lblNewLabel_6.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_6.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_6.setBounds(399, 463, 160, 25);
		panel.add(lblNewLabel_6);
		
		JLabel lblNewLabel_7 = new JLabel("Absent Days:");
		lblNewLabel_7.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_7.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_7.setBounds(399, 354, 160, 28);
		panel.add(lblNewLabel_7);
		
		JLabel lblNewLabel_8 = new JLabel("Net Salary:");
		lblNewLabel_8.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_8.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_8.setBounds(399, 521, 160, 25);
		panel.add(lblNewLabel_8);
		
		JLabel lblNewLabel_9 = new JLabel("Employee Salary");
		lblNewLabel_9.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_9.setFont(new Font("Tahoma", Font.BOLD, 27));
		lblNewLabel_9.setBounds(310, 33, 300, 42);
		panel.add(lblNewLabel_9);
		
		JButton btnNewButton_2 = new JButton("DELETE");
		btnNewButton_2.setForeground(new Color(255, 255, 255));
		btnNewButton_2.setBackground(Color.GRAY);
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try
				{
					String sql = "delete from employee_salary where employee_id = '"+employee_id.getText()+"' ";
					String result = db.delete(sql);
					JOptionPane.showMessageDialog(null, result);
					
				}
				catch(Exception ex)
				{
					System.out.println(ex.toString());
				}
			}
		});
		btnNewButton_2.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton_2.setBounds(544, 613, 120, 38);
		panel.add(btnNewButton_2);
		
		JButton btnNewButton_4 = new JButton("Exit");
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Employee_Details obj = new Employee_Details();
				obj.setVisible(true);
			}
		});
		btnNewButton_4.setIcon(new ImageIcon("C:\\project\\images\\exit.jpg"));
		btnNewButton_4.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton_4.setBounds(829, 33, 104, 36);
		panel.add(btnNewButton_4);
		
		JButton btnNewButton_5 = new JButton("Search");
		btnNewButton_5.setIcon(new ImageIcon("C:\\project\\images\\s.png"));
		btnNewButton_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
            String Pay_no = pay_no.getText();
				
				try
		          {
					  Connection cn = null;
					  Statement st = null;
					  
					    
		              Class.forName("com.mysql.jdbc.Driver");
		              cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
		              st=cn.createStatement();
		              String sql = "select * from employee_salary where pay_no = '"+Pay_no+"' "; 
		              ResultSet rs=st.executeQuery(sql);
		              while(rs.next())
		              {
		            	  employee_name.setText(rs.getString("employee_name"));
		            	  employee_id.setText(rs.getString("employee_id"));
		                  salary.setText(rs.getString("salary"));
		                  //pay_date.setDate(rs.getString("pay_date"));
		                  absent_days.setText(rs.getString("absent_days"));
		            	  present_days.setText(rs.getString("present_days"));
		                  deduct_amount.setText(rs.getString("deduct_amount"));
		                  net_salary.setText(rs.getString("net_salary"));
		                  
		                  
		              }
		              
		          }
		          catch (Exception ex)
		          {
		        	  System.out.println(ex.toString());
		              
		          }
			}
		});
		btnNewButton_5.setFont(new Font("Tahoma", Font.BOLD, 17));
		btnNewButton_5.setBounds(708, 81, 143, 29);
		panel.add(btnNewButton_5);
		
		JLabel lblNewLabel_10 = new JLabel("");
		lblNewLabel_10.setIcon(new ImageIcon("C:\\project\\images\\sallery.jpeg"));
		lblNewLabel_10.setBounds(94, 172, 225, 230);
		panel.add(lblNewLabel_10);
		
		JDateChooser pay_date = new JDateChooser();
		pay_date.setBounds(614, 307, 233, 28);
		panel.add(pay_date);
		
		JButton btnNewButton = new JButton("ADD");
		btnNewButton.setForeground(new Color(255, 255, 255));
		btnNewButton.setBackground(Color.GRAY);
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Date c_date = pay_date.getDate();
				SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
				String date1 = formatter.format(c_date);
				try
				{
					String sql = "insert into employee_salary (employee_id, employee_name, pay_no, salary, pay_date, absent_days, present_days, deduct_amount, net_salary) values('"+employee_id.getText()+"' , '"+employee_name.getText()+"' , '"+pay_no.getText()+"' , '"+salary.getText()+"' , '"+date1+"' , '"+absent_days.getText()+"', '"+present_days.getText()+"', '"+deduct_amount.getText()+"','"+net_salary.getText()+"')";
					String result = db.Insert(sql);
					JOptionPane.showMessageDialog(null, result);
					
				} 
				catch(Exception ex)
				{
					System.out.println(ex.toString());
				}
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton.setBounds(187, 613, 120, 38);
		panel.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("UPDATE");
		btnNewButton_1.setForeground(new Color(255, 255, 255));
		btnNewButton_1.setBackground(Color.GRAY);
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Date c_date = pay_date.getDate();
				SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
				String date1 = formatter.format(c_date);
				
				try
				{
					String sql = "update employee_salary set employee_id ='"+employee_id.getText()+"' , employee_name ='"+employee_name.getText()+"' , pay_no ='"+pay_no.getText()+"' , salary ='"+salary.getText()+"' , pay_date ='"+pay_date+"' , absent_days ='"+absent_days.getText()+"' , present_days='"+present_days.getText()+"' , deduct_amount ='"+deduct_amount.getText()+"' , net_salary='"+net_salary.getText()+"' where employee_id = '"+employee_id.getText()+"' ";
					String result = db.update(sql);
					JOptionPane.showMessageDialog(null, result);
					
				} 
				catch(Exception ex)
				{
					System.out.println(ex.toString());
				}


				
			}
		});
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton_1.setBounds(356, 613, 120, 38);
		panel.add(btnNewButton_1);
		
		JButton btnNewButton_3 = new JButton("CLEAR");
		btnNewButton_3.setForeground(new Color(255, 255, 255));
		btnNewButton_3.setBackground(Color.GRAY);
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				employee_id.setText("");
				employee_name.setText("");
				pay_no.setText("");
				salary.setText("");
				pay_date.setDate(null);	
				absent_days.setText("");
				present_days.setText("");
				deduct_amount.setText("");
				net_salary.setText("");

				auto_id();


			}
		});
		btnNewButton_3.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton_3.setBounds(715, 613, 120, 38);
		panel.add(btnNewButton_3);
		
		auto_id();
	}
}

