import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.view.JasperViewer;

import javax.swing.AbstractButton;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.HashMap;
import java.util.Map;
import java.awt.event.ActionEvent;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JTextField;

public class Report extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField id;
	private JTextField s_date;
	protected AbstractButton date2;
	protected AbstractButton date1;
	private JTextField e_date;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Report frame = new Report();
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
	public Report() {
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1883, 1096);
		contentPane = new JPanel();
		contentPane.setBackground(Color.LIGHT_GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnNewButton = new JButton("Product List");
		btnNewButton.setFont(new Font("Dialog", Font.BOLD, 20));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				

				 Connection cn=null;
								     
						           try
						           {
							           Class.forName("com.mysql.jdbc.Driver");
							           System.out.println("Driver Registered");
									   cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
							           System.out.println("Connection Success"); 
							           String path="C:\\project\\src\\report\\add_product.jrxml";
							           JasperDesign design = JRXmlLoader.load(path);
							           //JasperReport report = JasperCompileManager.compileReport(design);
							           JasperReport jr=JasperCompileManager.compileReport(design);
							           
							           JasperPrint jp=JasperFillManager.fillReport(jr, null, cn);
							           JasperViewer jv=new JasperViewer(jp);
							           JasperViewer.viewReport(jp,false);
						           }catch(Exception ex)
						           {
						        	   System.out.println(ex);
						           }

				
			}
		});
		btnNewButton.setBounds(356, 128, 187, 51);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Billing");
		btnNewButton_1.setFont(new Font("Dialog", Font.BOLD, 20));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				

				 Connection cn=null;
								     
						           try
						           {
							           Class.forName("com.mysql.jdbc.Driver");
							           System.out.println("Driver Registered");
									   cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
							           System.out.println("Connection Success"); 
							           String path="C:\\project\\src\\report\\billing.jrxml";
							           JasperDesign design = JRXmlLoader.load(path);
							           //JasperReport report = JasperCompileManager.compileReport(design);
							           JasperReport jr=JasperCompileManager.compileReport(design);
							           
							           JasperPrint jp=JasperFillManager.fillReport(jr, null, cn);
							           JasperViewer jv=new JasperViewer(jp);
							           JasperViewer.viewReport(jp,false);
						           }catch(Exception ex)
						           {
						        	   System.out.println(ex);
						           }
			}
		});
		btnNewButton_1.setBounds(575, 128, 188, 51);
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("Supplier Details");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 Connection cn=null;
			     
		           try
		           {
			           Class.forName("com.mysql.jdbc.Driver");
			           System.out.println("Driver Registered");
					   cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
			           System.out.println("Connection Success"); 
			           String path="C:\\project\\src\\report\\supplier_details.jrxml";
			           JasperDesign design = JRXmlLoader.load(path);
			           //JasperReport report = JasperCompileManager.compileReport(design);
			           JasperReport jr=JasperCompileManager.compileReport(design);
			           
			           JasperPrint jp=JasperFillManager.fillReport(jr, null, cn);
			           JasperViewer jv=new JasperViewer(jp);
			           JasperViewer.viewReport(jp,false);
		           }catch(Exception ex)
		           {
		        	   System.out.println(ex);
		           }
			}
		});
		btnNewButton_2.setFont(new Font("Dialog", Font.BOLD, 20));
		btnNewButton_2.setBounds(807, 225, 204, 51);
		contentPane.add(btnNewButton_2);
		
		JButton btnNewButton_3 = new JButton("Customer Details");
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Connection cn=null;
			     
		           try
		           {
			           Class.forName("com.mysql.jdbc.Driver");
			           System.out.println("Driver Registered");
					   cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
			           System.out.println("Connection Success"); 
			           String path="C:\\project\\src\\report\\customer_details.jrxml";
			           JasperDesign design = JRXmlLoader.load(path);
			           //JasperReport report = JasperCompileManager.compileReport(design);
			           JasperReport jr=JasperCompileManager.compileReport(design);
			           
			           JasperPrint jp=JasperFillManager.fillReport(jr, null, cn);
			           JasperViewer jv=new JasperViewer(jp);
			           JasperViewer.viewReport(jp,false);
		           }catch(Exception ex)
		           {
		        	   System.out.println(ex);
		           }
			}
		});
		btnNewButton_3.setFont(new Font("Dialog", Font.BOLD, 20));
		btnNewButton_3.setBounds(807, 128, 204, 51);
		contentPane.add(btnNewButton_3);
		
		JButton btnNewButton_4 = new JButton("Employee Details");
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Connection cn=null;
			     
		           try
		           {
			           Class.forName("com.mysql.jdbc.Driver");
			           System.out.println("Driver Registered");
					   cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
			           System.out.println("Connection Success"); 
			           String path="C:\\project\\src\\report\\employee_details.jrxml";
			           JasperDesign design = JRXmlLoader.load(path);
			           //JasperReport report = JasperCompileManager.compileReport(design);
			           JasperReport jr=JasperCompileManager.compileReport(design);
			           
			           JasperPrint jp=JasperFillManager.fillReport(jr, null, cn);
			           JasperViewer jv=new JasperViewer(jp);
			           JasperViewer.viewReport(jp,false);
		           }catch(Exception ex)
		           {
		        	   System.out.println(ex);
		           }
			}
		});
		btnNewButton_4.setFont(new Font("Dialog", Font.BOLD, 20));
		btnNewButton_4.setBounds(1063, 128, 210, 51);
		contentPane.add(btnNewButton_4);
		
		JButton btnNewButton_5 = new JButton("Employee Salary");
		btnNewButton_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Connection cn=null;
			     
		           try
		           {
			           Class.forName("com.mysql.jdbc.Driver");
			           System.out.println("Driver Registered");
					   cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
			           System.out.println("Connection Success"); 
			           String path="C:\\project\\src\\report\\employee salary.jrxml";
			           JasperDesign design = JRXmlLoader.load(path);
			           //JasperReport report = JasperCompileManager.compileReport(design);
			           JasperReport jr=JasperCompileManager.compileReport(design);
			           
			           JasperPrint jp=JasperFillManager.fillReport(jr, null, cn);
			           JasperViewer jv=new JasperViewer(jp);
			           JasperViewer.viewReport(jp,false);
		           }catch(Exception ex)
		           {
		        	   System.out.println(ex);
		           }
			}
		});
		btnNewButton_5.setFont(new Font("Dialog", Font.BOLD, 20));
		btnNewButton_5.setBounds(344, 226, 204, 48);
		contentPane.add(btnNewButton_5);
		
		JButton btnNewButton_6 = new JButton("Purchase Item");
		btnNewButton_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Connection cn=null;
			     
		           try
		           {
			           Class.forName("com.mysql.jdbc.Driver");
			           System.out.println("Driver Registered");
					   cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
			           System.out.println("Connection Success"); 
			           String path="C:\\project\\src\\report\\purchase_items.jrxml";
			           JasperDesign design = JRXmlLoader.load(path);
			           //JasperReport report = JasperCompileManager.compileReport(design);
			           JasperReport jr=JasperCompileManager.compileReport(design);
			           
			           JasperPrint jp=JasperFillManager.fillReport(jr, null, cn);
			           JasperViewer jv=new JasperViewer(jp);
			           JasperViewer.viewReport(jp,false);
		           }catch(Exception ex)
		           {
		        	   System.out.println(ex);
		           }
			}
		});
		btnNewButton_6.setFont(new Font("Dialog", Font.BOLD, 20));
		btnNewButton_6.setBounds(575, 225, 188, 51);
		contentPane.add(btnNewButton_6);
		
		JButton btnStockDetails = new JButton("Stock Details");
		btnStockDetails.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Connection cn=null;
			     
		           try
		           {
			           Class.forName("com.mysql.jdbc.Driver");
			           System.out.println("Driver Registered");
					   cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
			           System.out.println("Connection Success"); 
			           String path="C:\\project\\src\\report\\stock_details.jrxml";
			           JasperDesign design = JRXmlLoader.load(path);
			           //JasperReport report = JasperCompileManager.compileReport(design);
			           JasperReport jr=JasperCompileManager.compileReport(design);
			           
			           JasperPrint jp=JasperFillManager.fillReport(jr, null, cn);
			           JasperViewer jv=new JasperViewer(jp);
			           JasperViewer.viewReport(jp,false);
		           }catch(Exception ex)
		           {
		        	   System.out.println(ex);
		           }
				
			}
		});
		btnStockDetails.setFont(new Font("Dialog", Font.BOLD, 20));
		btnStockDetails.setBounds(1069, 225, 204, 51);
		contentPane.add(btnStockDetails);
		
		JLabel lblNewLabel = new JLabel("Enter ID");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel.setBounds(568, 342, 195, 42);
		contentPane.add(lblNewLabel);
		
		id = new JTextField();
		id.setBounds(773, 350, 187, 35);
		contentPane.add(id);
		id.setColumns(10);
		
		JButton btnNewButton_7 = new JButton("Id Wise Add Product ");
		btnNewButton_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String id1 = id.getText();
				
				Connection cn=null;
			     
		           try
		           {
			           Class.forName("com.mysql.jdbc.Driver");
			           System.out.println("Driver Registered");
					   cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
			           System.out.println("Connection Success"); 
			           String path="C:\\project\\src\\report\\id_wise_add_product.jrxml";
			           JasperDesign design = JRXmlLoader.load(path);
			           //JasperReport report = JasperCompileManager.compileReport(design);
			           JasperReport jr=JasperCompileManager.compileReport(design);
			           Map parameters = new HashMap();
			           parameters.put("id",id1);
			           JasperPrint jp=JasperFillManager.fillReport(jr, parameters, cn);
			           JasperViewer jv=new JasperViewer(jp);
			           JasperViewer.viewReport(jp,false);
		           }catch(Exception ex)
		           {
		        	   System.out.println(ex);
		           }
			}
		});
		btnNewButton_7.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnNewButton_7.setBounds(344, 426, 230, 42);
		contentPane.add(btnNewButton_7);
		
		JButton btnNewButton_8 = new JButton("Id Wise Customer Detail");
		btnNewButton_8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String id1 = id.getText();
				
				Connection cn=null;
			     
		           try
		           {
			           Class.forName("com.mysql.jdbc.Driver");
			           System.out.println("Driver Registered");
					   cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
			           System.out.println("Connection Success"); 
			           String path="C:\\project\\src\\report\\id_wise_customer_details.jrxml";
			           JasperDesign design = JRXmlLoader.load(path);
			           //JasperReport report = JasperCompileManager.compileReport(design);
			           JasperReport jr=JasperCompileManager.compileReport(design);
			           Map parameters = new HashMap();
			           parameters.put("id",id1);
			           JasperPrint jp=JasperFillManager.fillReport(jr, parameters, cn);
			           JasperViewer jv=new JasperViewer(jp);
			           JasperViewer.viewReport(jp,false);
		           }catch(Exception ex)
		           {
		        	   System.out.println(ex);
		           }
		
			}
		});
		btnNewButton_8.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnNewButton_8.setBounds(657, 426, 246, 42);
		contentPane.add(btnNewButton_8);
		
		JButton btnNewButton_9 = new JButton("Id Wise Supplier Detail");
		btnNewButton_9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String id1 = id.getText();
				
				Connection cn=null;
			     
		           try
		           {
			           Class.forName("com.mysql.jdbc.Driver");
			           System.out.println("Driver Registered");
					   cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
			           System.out.println("Connection Success"); 
			           String path="C:\\project\\src\\report\\id_wise_customer_details.jrxml";
			           JasperDesign design = JRXmlLoader.load(path);
			           //JasperReport report = JasperCompileManager.compileReport(design);
			           JasperReport jr=JasperCompileManager.compileReport(design);
			           Map parameters = new HashMap();
			           parameters.put("id",id1);
			           JasperPrint jp=JasperFillManager.fillReport(jr, parameters, cn);
			           JasperViewer jv=new JasperViewer(jp);
			           JasperViewer.viewReport(jp,false);
		           }catch(Exception ex)
		           {
		        	   System.out.println(ex);
		           }
			}
		});
		btnNewButton_9.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnNewButton_9.setBounds(993, 424, 246, 44);
		contentPane.add(btnNewButton_9);
		
		JLabel lblNewLabel_1 = new JLabel("Start Date");
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel_1.setBounds(384, 549, 195, 42);
		contentPane.add(lblNewLabel_1);
		
		s_date = new JTextField();
		s_date.setBounds(589, 557, 187, 35);
		contentPane.add(s_date);
		s_date.setColumns(10);
		
		JButton btnNewButton_10 = new JButton("Date Wise Add Product");
		btnNewButton_10.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String date11 = s_date.getText();
				String date22 = e_date.getText();
				
				Connection cn=null;
			     
		           try
		           {
			           Class.forName("com.mysql.jdbc.Driver");
			           System.out.println("Driver Registered");
					   cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
			           System.out.println("Connection Success"); 
			           String path="C:\\project\\src\\report\\date_wise_add_product.jrxml";
			           JasperDesign design = JRXmlLoader.load(path);
			           //JasperReport report = JasperCompileManager.compileReport(design);
			           JasperReport jr=JasperCompileManager.compileReport(design);
			           Map parameters = new HashMap();
			           parameters.put("date1",date11);
			           parameters.put("date2",date22);
			           JasperPrint jp=JasperFillManager.fillReport(jr, parameters, cn);
			           JasperViewer jv=new JasperViewer(jp);
			           JasperViewer.viewReport(jp,false);
		           }catch(Exception ex)
		           {
		        	   System.out.println(ex);
		           }
			}
		});
		btnNewButton_10.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnNewButton_10.setBounds(449, 645, 222, 42);
		contentPane.add(btnNewButton_10);
		
		JButton btnNewButton_11 = new JButton("Date Wise Employee Detail");
		btnNewButton_11.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String date1 = s_date.getText();
				String date2 = e_date.getText();
				
				
				Connection cn=null;
			     
		           try
		           {
			           Class.forName("com.mysql.jdbc.Driver");
			           System.out.println("Driver Registered");
					   cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
			           System.out.println("Connection Success"); 
			           String path="C:\\project\\src\\report\\date_wise_employee_details.jrxml";
			           JasperDesign design = JRXmlLoader.load(path);
			           //JasperReport report = JasperCompileManager.compileReport(design);
			           JasperReport jr=JasperCompileManager.compileReport(design);
			           Map parameters = new HashMap();
			           parameters.put("date1",date1);
			           parameters.put("date2",date2);
			           
			           JasperPrint jp=JasperFillManager.fillReport(jr, parameters, cn);
			           JasperViewer jv=new JasperViewer(jp);
			           JasperViewer.viewReport(jp,false);
		           }catch(Exception ex)
		           {
		        	   System.out.println(ex);
		           }
			}
		});
		btnNewButton_11.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnNewButton_11.setBounds(773, 645, 269, 42);
		contentPane.add(btnNewButton_11);
		
		JLabel lblNewLabel_2 = new JLabel("End Date");
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel_2.setBounds(823, 558, 148, 33);
		contentPane.add(lblNewLabel_2);
		
		e_date = new JTextField();
		e_date.setBounds(987, 556, 187, 35);
		contentPane.add(e_date);
		e_date.setColumns(10);
	}
}