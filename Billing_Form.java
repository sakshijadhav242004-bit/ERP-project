
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JSpinner;
import javax.swing.border.LineBorder;
import java.awt.Color;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import net.proteanit.sql.DbUtils;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.view.JasperViewer;

import java.awt.SystemColor;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JScrollPane;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import com.toedter.calendar.JDateChooser;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Billing_Form extends JFrame {

	private JPanel contentPane;
	private JTextField bill_id;
	private JTextField customer_id;
	private JTextField customer_name;
	private JTextField product_id;
	private JTextField product_name;
	private JTextField brand_name;
	private JTextField product_price;
	private JTextField total;
	private JTextField total_amount;
	private JTextField cgst;
	private JTextField discount;
	private JTextField grand_total;
	private JTextField sgst;
	private JTable table;
	private JTextField spinner1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Billing_Form frame = new Billing_Form();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	
	
	protected void fetch_cart2(String var1)
	{
		try
		{
			 Connection cn = null;
			 Statement st = null;
			
			 PreparedStatement pst = null;
			 Class.forName("com.mysql.jdbc.Driver");
             cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
             
             String sql = "select product_id, product_name, quantity, product_price, total from add_to_cart where bill_id='"+var1+"'";
             pst = cn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery(sql);
             
             table.setModel(DbUtils.resultSetToTableModel(rs));
		}
		catch(Exception ex)
		{
			JOptionPane.showMessageDialog(null, ex.toString());
		}
		
	}
	
	public void fetch_cart(String var1)
	{
		
		Double t1=0.0;
		try
		{
			 Connection cn = null;
			 Statement st = null;
             PreparedStatement pst =null;
			 Class.forName("com.mysql.jdbc.Driver");
             cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
             st=cn.createStatement();
             String sql = "select * from add_to_cart where bill_id='"+var1+"'";
             pst = cn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery(sql);
             
             while(rs.next())
             {
            	 t1 += Double.parseDouble(rs.getString("total"));
             }
             
             
             total_amount.setText(String.valueOf(t1));
             fetch_cart2(var1);
	
		}
		catch(Exception ex)
		{
			JOptionPane.showMessageDialog(null, ex.toString());
		}
		
	}
	
	public void auto_id()
	{
    
      int count=1;
		
		try
		{
			  Connection cn = null;
			  Statement st = null;
			  PreparedStatement pst =null;
			  Class.forName("com.mysql.jdbc.Driver");
              cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
              st=cn.createStatement();
              String sql = "select * from billing ";
              pst=cn.prepareStatement(sql);
              ResultSet rs=pst.executeQuery(sql);
              
              while(rs.next())
              {
            	 
            	  count = Integer.parseInt(rs.getString("bill_id"));
            	  count++;
              }
              
             
              bill_id.setText(String.valueOf(count));
		}
		catch (Exception ex) {

			JOptionPane.showMessageDialog(null, ex.toString());
		}
	}
	
	
	
	/**
	 * Create the frame.
	 */
	public Billing_Form() {
		
		Database db = new Database();
		String result = db.Connectdb();
		System.out.println(result);
		
		setResizable(false);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1600, 1017);
		contentPane = new JPanel();
		contentPane.setBackground(Color.GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(Color.LIGHT_GRAY);
		panel.setBorder(new LineBorder(Color.DARK_GRAY, 3));
		panel.setBounds(203, 42, 1141, 319);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Bill_id");
		lblNewLabel.setBounds(10, 68, 109, 22);
		lblNewLabel.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 16));
		panel.add(lblNewLabel);
		
		bill_id = new JTextField();
		bill_id.setBounds(129, 69, 68, 30);
		bill_id.setFont(new Font("Tahoma", Font.PLAIN, 18));
		panel.add(bill_id);
		bill_id.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Date");
		lblNewLabel_1.setBounds(387, 69, 93, 21);
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Customer ID");
		lblNewLabel_2.setBounds(10, 119, 109, 24);
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.RIGHT);
		panel.add(lblNewLabel_2);
		
		customer_id = new JTextField();
		customer_id.setBounds(129, 121, 101, 30);
		customer_id.setFont(new Font("Tahoma", Font.PLAIN, 18));
		customer_id.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				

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
            	  
              }
		}
		catch (Exception ex) {

			System.out.println(ex.toString());
		}
				
				
			}
		});
		panel.add(customer_id);
		customer_id.setColumns(10);
		
		JLabel lblNewLabel_3 = new JLabel("Customer Name");
		lblNewLabel_3.setBounds(359, 120, 121, 22);
		lblNewLabel_3.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 16));
		panel.add(lblNewLabel_3);
		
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
		customer_name.setBounds(490, 121, 236, 30);
		customer_name.setFont(new Font("Tahoma", Font.PLAIN, 18));
		panel.add(customer_name);
		customer_name.setColumns(10);
		
		JLabel lblNewLabel_5 = new JLabel("Billing Form");
		lblNewLabel_5.setBounds(434, 11, 292, 30);
		lblNewLabel_5.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_5.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 26));
		panel.add(lblNewLabel_5);
		
		JLabel lblNewLabel_6 = new JLabel("Product ID");
		lblNewLabel_6.setBounds(10, 172, 109, 22);
		lblNewLabel_6.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_6.setFont(new Font("Tahoma", Font.PLAIN, 16));
		panel.add(lblNewLabel_6);
		
		product_id = new JTextField();
		product_id.setBounds(129, 173, 101, 29);
		product_id.setFont(new Font("Tahoma", Font.PLAIN, 18));
		product_id.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				  String Product_id = product_id.getText();
					
					try
					{
						  Connection cn = null;
						  Statement st = null;
						  
						  Class.forName("com.mysql.jdbc.Driver");
			              cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
			              st=cn.createStatement();
			              String sql = "select * from add_product where product_id = '"+Product_id+"' ";
			              ResultSet rs=st.executeQuery(sql);
			              
			              while(rs.next())
			              {
			            	  product_name.setText(rs.getString("product_name"));
			            	  brand_name.setText(rs.getString("brand_name"));
			            	  product_price.setText(rs.getString("product_price"));
			            	
			            }
					}
					catch (Exception ex) {

						JOptionPane.showMessageDialog(null, ex.toString());
					}
			}
		});
		panel.add(product_id);
		product_id.setColumns(10);
		
		JLabel lblNewLabel_7 = new JLabel("Product Name");
		lblNewLabel_7.setBounds(359, 172, 121, 22);
		lblNewLabel_7.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_7.setHorizontalAlignment(SwingConstants.RIGHT);
		panel.add(lblNewLabel_7);
		
		product_name = new JTextField();
		product_name.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent evt) {
				if (Character.isAlphabetic(evt.getKeyChar())  || evt.getKeyCode()==46 || evt.getKeyCode()==32 || evt.getKeyCode() == evt.VK_BACK_SPACE)
				 {
					product_name.setEditable(true);
				        
				    }
				 else 
				{
					 product_name.setEditable(false);
				       
				    }
			}
		});
		product_name.setBounds(490, 173, 236, 29);
		product_name.setFont(new Font("Tahoma", Font.PLAIN, 18));
		panel.add(product_name);
		product_name.setColumns(10);
		
		JLabel lblNewLabel_8 = new JLabel("Brand Name");
		lblNewLabel_8.setBounds(747, 172, 127, 22);
		lblNewLabel_8.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_8.setFont(new Font("Tahoma", Font.PLAIN, 16));
		panel.add(lblNewLabel_8);
		
		brand_name = new JTextField();
		brand_name.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent evt) {
				if (Character.isAlphabetic(evt.getKeyChar())  || evt.getKeyCode()==46 || evt.getKeyCode()==32 || evt.getKeyCode() == evt.VK_BACK_SPACE)
				 {
					brand_name.setEditable(true);
				        
				    }
				 else 
				{
					 brand_name.setEditable(false);
				       
				    }
			}
		});
		brand_name.setBounds(884, 172, 227, 30);
		brand_name.setFont(new Font("Tahoma", Font.PLAIN, 18));
		panel.add(brand_name);
		brand_name.setColumns(10);
		
		JLabel lblNewLabel_9 = new JLabel("Quantity");
		lblNewLabel_9.setBounds(371, 223, 109, 22);
		lblNewLabel_9.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_9.setFont(new Font("Tahoma", Font.PLAIN, 16));
		panel.add(lblNewLabel_9);
		
		JLabel lblNewLabel_10 = new JLabel("Product_Price");
		lblNewLabel_10.setBounds(10, 223, 109, 22);
		lblNewLabel_10.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_10.setHorizontalAlignment(SwingConstants.RIGHT);
		panel.add(lblNewLabel_10);
		
		product_price = new JTextField();
		product_price.setBounds(129, 224, 158, 30);
		product_price.setFont(new Font("Tahoma", Font.PLAIN, 18));
		panel.add(product_price);
		product_price.setColumns(10);
		
		JLabel lblNewLabel_11 = new JLabel("Total");
		lblNewLabel_11.setBounds(747, 223, 127, 22);
		lblNewLabel_11.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_11.setFont(new Font("Tahoma", Font.PLAIN, 16));
		panel.add(lblNewLabel_11);
		
		total = new JTextField();
		total.setBounds(884, 224, 148, 30);
		total.setFont(new Font("Tahoma", Font.PLAIN, 18));
		panel.add(total);
		total.setColumns(10);
		
		JButton btnNewButton_3 = new JButton("Add To Cart");
		btnNewButton_3.setBounds(371, 270, 155, 39);
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
				try
				{
					String sql = "insert into add_to_cart (bill_id, customer_id, customer_name, product_id, product_name, brand_name, product_price, total, quantity) values ( '"+bill_id.getText()+"' , '"+customer_id.getText()+"' , '"+customer_name.getText()+"'  , '"+product_id.getText()+"' , '"+product_name.getText()+"' , '"+brand_name.getText()+"' , '"+product_price.getText()+"' , '"+total.getText()+"', '"+spinner1.getText()+"') ";
					String result = db.Insert(sql);
					JOptionPane.showMessageDialog(null, result);                                                                                                                                                                                                                                                                                                                
					
					fetch_cart(bill_id.getText());
				}
				catch(Exception ex)
				{
					System.out.println(ex.toString());
				}
				
			}
		});
		btnNewButton_3.setFont(new Font("Tahoma", Font.BOLD, 17));
		panel.add(btnNewButton_3);
		
		JButton btnNewButton_4 = new JButton("Remove");
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try
				{
					String sql = "delete from billing where bill_id = '"+bill_id.getText()+"' ";
					String result = db.delete(sql);
					JOptionPane.showMessageDialog(null, result);
					
				}
				catch(Exception ex)
				{
					System.out.println(ex.toString());
				}
			}
		});
		btnNewButton_4.setBounds(672, 271, 121, 38);
		btnNewButton_4.setFont(new Font("Tahoma", Font.BOLD, 17));
		panel.add(btnNewButton_4);
		
		spinner1 = new JTextField();
		spinner1.setBounds(491, 225, 158, 29);
		spinner1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		spinner1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				Double qty = Double.parseDouble(spinner1.getText());
				Double price = Double.parseDouble(product_price.getText());
				
				
				Double total1 = qty * price;
				
				total.setText(String.valueOf(total1));
				
			}
		});
		panel.add(spinner1);
		spinner1.setColumns(10);
		
		JDateChooser dateChooser = new JDateChooser();
		dateChooser.setBounds(490, 68, 236, 31);
		panel.add(dateChooser);
		
		JButton btnNewButton_1_1 = new JButton("Exit");
		btnNewButton_1_1.setBounds(972, 33, 119, 39);
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Home_Page obj = new Home_Page();
				obj.setVisible(true);

			}
		});
		btnNewButton_1_1.setIcon(new ImageIcon("C:\\project\\images\\exit.jpg"));
		btnNewButton_1_1.setFont(new Font("Tahoma", Font.BOLD, 17));
		panel.add(btnNewButton_1_1);
		
		JButton btnNewButton_1_1_1 = new JButton("Search");
		btnNewButton_1_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String Bill_id = bill_id.getText();

				try
				{
					  Connection cn = null;
					  Statement st = null;
					  
					  Class.forName("com.mysql.jdbc.Driver");
				      cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
				      st=cn.createStatement();
				      String sql = "select * from billing where bill_id = '"+Bill_id+"' ";
				      ResultSet rs=st.executeQuery(sql);
				      
				      while(rs.next())
				      {
				    	  //dateChooser.setDate(rs.getString("date"));
				    	  
				      }
				}
				catch (Exception ex) {

					System.out.println(ex.toString());
				}
				 
			}
		});
		btnNewButton_1_1_1.setIcon(new ImageIcon("C:\\project\\images\\s.png"));
		btnNewButton_1_1_1.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnNewButton_1_1_1.setBounds(206, 70, 141, 27);
		panel.add(btnNewButton_1_1_1);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(Color.LIGHT_GRAY);
		panel_1.setBorder(new LineBorder(Color.DARK_GRAY, 3));
		panel_1.setBounds(203, 483, 1141, 259);
		contentPane.add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblNewLabel_12 = new JLabel("Total Amount:");
		lblNewLabel_12.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_12.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_12.setBounds(605, 21, 149, 31);
		panel_1.add(lblNewLabel_12);
		
		total_amount = new JTextField();
		total_amount.setFont(new Font("Tahoma", Font.PLAIN, 18));
		total_amount.setBounds(764, 21, 121, 31);
		panel_1.add(total_amount);
		total_amount.setColumns(10);
		
		JLabel lblNewLabel_13 = new JLabel("SGST:");
		lblNewLabel_13.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_13.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_13.setBounds(900, 21, 85, 31);
		panel_1.add(lblNewLabel_13);
		
		sgst = new JTextField();
		sgst.setFont(new Font("Tahoma", Font.PLAIN, 18));
		sgst.setBounds(995, 21, 115, 31);
		panel_1.add(sgst);
		sgst.setColumns(10);
		
		JLabel lblNewLabel_14 = new JLabel("CGST:");
		lblNewLabel_14.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_14.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_14.setBounds(895, 67, 90, 32);
		panel_1.add(lblNewLabel_14);
		
		cgst = new JTextField();
		cgst.setFont(new Font("Tahoma", Font.PLAIN, 18));
		cgst.setBounds(995, 67, 115, 32);
		panel_1.add(cgst);
		cgst.setColumns(10);
		
		JLabel lblNewLabel_15 = new JLabel("Discount:");
		lblNewLabel_15.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_15.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_15.setBounds(900, 115, 94, 29);
		panel_1.add(lblNewLabel_15);
		
		discount = new JTextField();
		discount.setFont(new Font("Tahoma", Font.PLAIN, 18));
		discount.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				Double tamt = Double.parseDouble(total_amount.getText());
				Double tsgst = Double.parseDouble(sgst.getText());
				Double tcgst = Double.parseDouble(cgst.getText());
				Double dis = Double.parseDouble(discount.getText());
				
				Double totalbill = tamt+ tsgst + tcgst;
				
				totalbill = totalbill - (totalbill * dis)/100;
				
				grand_total.setText(String.valueOf(totalbill));
				
			}
		});
		discount.setBounds(995, 112, 115, 32);
		panel_1.add(discount);
		discount.setColumns(10);
		
		JLabel lblNewLabel_16 = new JLabel("Grand Total:");
		lblNewLabel_16.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_16.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_16.setBounds(831, 153, 158, 29);
		panel_1.add(lblNewLabel_16);
		
		grand_total = new JTextField();
		grand_total.setFont(new Font("Tahoma", Font.PLAIN, 18));
		grand_total.setBounds(995, 154, 115, 31);
		panel_1.add(grand_total);
		grand_total.setColumns(10);
		
		JButton btnNewButton_5 = new JButton("Add");
		btnNewButton_5.setForeground(new Color(255, 255, 255));
		btnNewButton_5.setBackground(new Color(128, 128, 128));
		btnNewButton_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			    Date date1 = dateChooser.getDate();
				SimpleDateFormat formatter = new SimpleDateFormat("dd/mm/yyyy");
				String date = formatter.format(date1);
				
				try
				{
					String sql = "insert into billing (bill_id, customer_id, customer_name, date, total_amount, sgst, cgst, discount, grand_total) values ( '"+bill_id.getText()+"' , '"+customer_id.getText()+"' , '"+customer_name.getText()+"'  , '"+dateChooser.getDate()+"' , '"+total_amount.getText()+"' ,  '"+sgst.getText()+"', '"+cgst.getText()+"' , '"+discount.getText()+"' , '"+grand_total.getText()+"') ";
					String result = db.Insert(sql);                                                                                                                                                                                                                                                                                                                                                                                                      
					JOptionPane.showMessageDialog(null, result);                                                                                                                                                                                                                                                                                                                
					
				
				}
				catch(Exception ex)
				{
					System.out.println(ex.toString());
				}
				
			}
		});
		btnNewButton_5.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_5.setBounds(62, 191, 121, 38);
		panel_1.add(btnNewButton_5);
		
		JButton btnNewButton_6 = new JButton("Update");
		btnNewButton_6.setForeground(new Color(255, 255, 255));
		btnNewButton_6.setBackground(new Color(128, 128, 128));
		btnNewButton_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try
				{
					String sql = "update billing set customer_name = '"+customer_name.getText()+"' , date = '"+dateChooser+"' , total_amount = '"+total_amount.getText()+"' , sgst = '"+sgst.getText()+"' , cgst = '"+cgst.getText()+"' , discount = '"+discount.getText()+"' , grand_total = '"+grand_total.getText()+"' where bill_id = '"+bill_id.getText()+"' ,   ";
					String result = db.update(sql);
					JOptionPane.showMessageDialog(null, result);
					
					
				}
				catch(Exception ex)
				{
					System.out.println(ex.toString());
				}
				
			}
		});
		btnNewButton_6.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_6.setBounds(251, 191, 121, 38);
		panel_1.add(btnNewButton_6);
		
		JButton btnNewButton_7 = new JButton("Delete");
		btnNewButton_7.setForeground(new Color(255, 255, 255));
		btnNewButton_7.setBackground(new Color(128, 128, 128));
		btnNewButton_7.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try
				{
					String sql = "delete from billing where bill_id = '"+bill_id.getText()+"' ";
					String result = db.delete(sql);
					JOptionPane.showMessageDialog(null, result);
					
				}
				catch(Exception ex)
				{
					System.out.println(ex.toString());
				}
			}
		});
		btnNewButton_7.setBounds(448, 191, 121, 38);
		panel_1.add(btnNewButton_7);
		
		JButton btnNewButton_1 = new JButton("Clear");
		btnNewButton_1.setForeground(new Color(255, 255, 255));
		btnNewButton_1.setBackground(new Color(128, 128, 128));
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				dateChooser.setDate(null);
				customer_id.setText("");
				customer_name.setText("");
				product_id.setText("");
				product_name.setText("");
				brand_name.setText("");
				product_price.setText("");
				spinner1.setText("");
				total.setText("");
				total_amount.setText("");
				sgst.setText("");
				cgst.setText("");
				discount.setText("");
				grand_total.setText("");
				auto_id();
			}
		});
		btnNewButton_1.setBounds(640, 191, 121, 38);
		panel_1.add(btnNewButton_1);
		
		JButton btnNewButton = new JButton("Print");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String id1 = bill_id.getText();
				
				Connection cn=null;
			     
		           try
		           {
			           Class.forName("com.mysql.jdbc.Driver");
			           System.out.println("Driver Registered");
					   cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
			           System.out.println("Connection Success"); 
			           String path="C:\\project\\src\\report\\customer_bill_form.jrxml";
			           JasperDesign design = JRXmlLoader.load(path);
			           //JasperReport report = JasperCompileManager.compileReport(design);
			           JasperReport jr=JasperCompileManager.compileReport(design);
			           Map parameters = new HashMap();
			           parameters.put("id", id1);
			           JasperPrint jp=JasperFillManager.fillReport(jr, parameters, cn);
			           JasperViewer jv=new JasperViewer(jp);
			           JasperViewer.viewReport(jp,false);
		           }catch(Exception ex)
		           {
		        	   System.out.println(ex);
		           }
				
				
			}
		});
		btnNewButton.setForeground(Color.WHITE);
		btnNewButton.setBackground(Color.GRAY);
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton.setBounds(830, 192, 115, 33);
		panel_1.add(btnNewButton);
		
		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(203, 361, 1141, 124);
		contentPane.add(scrollPane_1);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane_1.setViewportView(scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
		table.setModel(new DefaultTableModel(
			new Object[][] {
				{null, null, null, null, null},
				{null, null, null, null, null},
				{null, null, null, null, null},
				{null, null, null, null, null},
				{null, null, null, null, null},
				{null, null, null, null, null},
				{null, null, null, null, null},
			},
			new String[] {
				"Product ID", "Product Name", "Quantity", "Price", "Total"
			}
			
			
		));
		auto_id();
	}
}
