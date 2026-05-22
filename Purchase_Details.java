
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

import java.awt.SystemColor;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.JScrollPane;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import com.toedter.calendar.JDateChooser;

public class Purchase_Details extends JFrame {

	private JPanel contentPane;
	private JTextField purchase_id;
	private JTextField supplier_id;
	private JTextField supplier_name;
	private JTextField company_name;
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
	private JTextField quantity;
	private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Purchase_Details frame = new Purchase_Details();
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
             
             String sql = "select product_id, product_name, quantity, product_price, total from purchase_cart where purchase_id='"+var1+"'";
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
		
		int t1=0;
		try
		{
			Connection cn = null;
			 Statement st = null;
			 
             PreparedStatement pst = null;
			 Class.forName("com.mysql.jdbc.Driver");
            cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
            st=cn.createStatement();
            String sql = "select * from purchase_cart where purchase_id='"+var1+"'";
            pst = cn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery(sql);
            
            while(rs.next())
            {
           	 t1+=Integer.parseInt(rs.getString("total"));
            }
            
            
            total_amount.setText(String.valueOf(t1));
            fetch_cart2(var1);
		}
		catch(Exception ex)
		{
			System.out.println(ex.toString());
		}
		
	}
	
	
	 public void auto_id()
		{
		  String var="";
	      int count=1;
			
			try
			{
				  Connection cn = null;
				  Statement st = null;
				  
		          PreparedStatement pst = null;

				  Class.forName("com.mysql.jdbc.Driver");
	              cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
	              st=cn.createStatement();
	              String sql = "select * from purchase_item ";
	              pst=cn.prepareStatement(sql);
	              ResultSet rs=pst.executeQuery(sql);
	              
	              while(rs.next())
	              {
	            	 
	            	  count = Integer.parseInt(rs.getString("purchase_id"));
	            	  count++;
	              }
	              
	              var = String.valueOf(count);
	              purchase_id.setText(String.valueOf(count));
			}
			catch (Exception ex) {

				System.out.println(ex.toString());
			}
		}
	
	 	
		
	/**
	 * Create the frame.
	 */
	public Purchase_Details() {
		
		Database db = new Database();
		String result = db.Connectdb();
		System.out.println(result);
		
		setResizable(false);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1894, 1097);
		contentPane = new JPanel();
		contentPane.setBackground(Color.GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(Color.LIGHT_GRAY);
		panel.setBorder(new LineBorder(new Color(0, 0, 0), 2));
		panel.setBounds(217, 45, 1141, 319);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Purchase ID");
		lblNewLabel.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel.setBounds(10, 68, 109, 22);
		panel.add(lblNewLabel);
		
		purchase_id = new JTextField();
		purchase_id.setFont(new Font("Tahoma", Font.PLAIN, 18));
		purchase_id.setBounds(129, 69, 67, 29);
		panel.add(purchase_id);
		purchase_id.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Date");
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_1.setBounds(387, 69, 93, 21);
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Supplier ID");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_2.setBounds(10, 119, 109, 24);
		panel.add(lblNewLabel_2);
		
		supplier_id = new JTextField();
		supplier_id.setFont(new Font("Tahoma", Font.PLAIN, 18));
		supplier_id.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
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
		            	  supplier_name.setText(rs.getString("supplier_name"));
		            	  company_name.setText(rs.getString("company_name"));
		              }
				}
				catch (Exception ex) {

					System.out.println(ex.toString());
				}
			}
		});
		supplier_id.setBounds(129, 121, 127, 29);
		panel.add(supplier_id);
		supplier_id.setColumns(10);
		
		JLabel lblNewLabel_3 = new JLabel("Supplier Name");
		lblNewLabel_3.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_3.setBounds(371, 120, 109, 22);
		panel.add(lblNewLabel_3);
		
		supplier_name = new JTextField();
		supplier_name.setFont(new Font("Tahoma", Font.PLAIN, 18));
		supplier_name.setBounds(490, 121, 236, 29);
		panel.add(supplier_name);
		supplier_name.setColumns(10);
		
		JLabel lblNewLabel_4 = new JLabel("Company Name");
		lblNewLabel_4.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_4.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_4.setBounds(747, 120, 127, 22);
		panel.add(lblNewLabel_4);
		
		company_name = new JTextField();
		company_name.setFont(new Font("Tahoma", Font.PLAIN, 18));
		company_name.setBounds(884, 120, 227, 30);
		panel.add(company_name);
		company_name.setColumns(10);
		
		JLabel lblNewLabel_5 = new JLabel("Purchase Detail");
		lblNewLabel_5.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_5.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 26));
		lblNewLabel_5.setBounds(434, 11, 292, 30);
		panel.add(lblNewLabel_5);
		
		JLabel lblNewLabel_6 = new JLabel("Product ID");
		lblNewLabel_6.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_6.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_6.setBounds(10, 172, 109, 22);
		panel.add(lblNewLabel_6);
		
		product_id = new JTextField();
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

					System.out.println(ex.toString());
				}
			}
		});
		product_id.setBounds(129, 173, 127, 29);
		panel.add(product_id);
		product_id.setColumns(10);
		
		JLabel lblNewLabel_7 = new JLabel("Product Name");
		lblNewLabel_7.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_7.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_7.setBounds(359, 172, 121, 22);
		panel.add(lblNewLabel_7);
		
		product_name = new JTextField();
		product_name.setFont(new Font("Tahoma", Font.PLAIN, 18));
		product_name.setBounds(490, 173, 236, 29);
		panel.add(product_name);
		product_name.setColumns(10);
		
		JLabel lblNewLabel_8 = new JLabel("Brand Name");
		lblNewLabel_8.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_8.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_8.setBounds(747, 172, 127, 22);
		panel.add(lblNewLabel_8);
		
		brand_name = new JTextField();
		brand_name.setFont(new Font("Tahoma", Font.PLAIN, 18));
		brand_name.setBounds(884, 172, 227, 30);
		panel.add(brand_name);
		brand_name.setColumns(10);
		
		JLabel lblNewLabel_9 = new JLabel("Quantity");
		lblNewLabel_9.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_9.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_9.setBounds(371, 223, 109, 22);
		panel.add(lblNewLabel_9);
		
		JLabel lblNewLabel_10 = new JLabel("Product_Price");
		lblNewLabel_10.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_10.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_10.setBounds(10, 223, 109, 22);
		panel.add(lblNewLabel_10);
		
		product_price = new JTextField();
		product_price.setFont(new Font("Tahoma", Font.PLAIN, 18));
		product_price.setBounds(129, 224, 158, 29);
		panel.add(product_price);
		product_price.setColumns(10);
		
		JLabel lblNewLabel_11 = new JLabel("Total");
		lblNewLabel_11.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_11.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_11.setBounds(747, 223, 127, 22);
		panel.add(lblNewLabel_11);
		
		total = new JTextField();
		total.setFont(new Font("Tahoma", Font.PLAIN, 18));
		total.setBounds(884, 224, 148, 29);
		panel.add(total);
		total.setColumns(10);
		
		JButton btnNewButton_3 = new JButton("Add To Cart");
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try
				{
					String sql = "insert into purchase_cart (purchase_id,  supplier_id, supplier_name, company_name, product_id, product_name, brand_name, product_price, total, quantity) values ( '"+purchase_id.getText()+"' ,  '"+supplier_id.getText()+"'  , '"+supplier_name.getText()+"' , '"+company_name.getText()+"' , '"+product_id.getText()+"' , '"+product_name.getText()+"' , '"+brand_name.getText()+"', '"+product_price.getText()+"', '"+total.getText()+"' ,  '"+quantity.getText()+"') ";
					String result = db.Insert(sql);
					JOptionPane.showMessageDialog(null, result);                                                                                                                                                                                                                                                                                                                
					
					fetch_cart(purchase_id.getText());
				}
				catch(Exception ex)
				{
					System.out.println(ex.toString());
				}
			}
		});
		btnNewButton_3.setFont(new Font("Tahoma", Font.BOLD, 17));
		btnNewButton_3.setBounds(387, 270, 139, 39);
		panel.add(btnNewButton_3);
		
		JButton btnNewButton_4 = new JButton("Remove");
		btnNewButton_4.setFont(new Font("Tahoma", Font.BOLD, 17));
		btnNewButton_4.setBounds(672, 271, 121, 38);
		panel.add(btnNewButton_4);
		
		quantity = new JTextField();
		quantity.setFont(new Font("Tahoma", Font.PLAIN, 18));
		quantity.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				Integer qty = Integer.parseInt(quantity.getText());
				Integer price = Integer.parseInt(product_price.getText());
				
				
				Integer total1 = qty * price;
				
				total.setText(String.valueOf(total1));
			}
		});
		
	    quantity.setBounds(490, 226, 158, 27);
		panel.add(quantity);
		quantity.setColumns(10);
		
		JDateChooser dateChooser = new JDateChooser();
		dateChooser.setBounds(492, 68, 156, 30);
		panel.add(dateChooser);
		
		JButton btnNewButton_1_1 = new JButton("Exit");
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Home_Page obj = new Home_Page();
				obj.setVisible(true);
			}
		});
		btnNewButton_1_1.setIcon(new ImageIcon("C:\\project\\images\\exit.jpg"));
		btnNewButton_1_1.setFont(new Font("Tahoma", Font.BOLD, 17));
		btnNewButton_1_1.setBounds(992, 22, 119, 39);
		panel.add(btnNewButton_1_1);
		
		JButton btnNewButton_1_1_1 = new JButton("Search");
		btnNewButton_1_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				

              String Purchase_id = purchase_id.getText();

				try
				{
					  Connection cn = null;
					  Statement st = null;
					  
					  Class.forName("com.mysql.jdbc.Driver");
				      cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
				      st=cn.createStatement();
				      String sql = "select * from purchase_details where purchase_id = '"+Purchase_id+"' ";
				      ResultSet rs=st.executeQuery(sql);
				      
				      while(rs.next())
				      {
				    	  //date.setText(rs.getString("date"));
				    
				    }
				}
				catch (Exception ex) {
				
					System.out.println(ex.toString());
				}
			}
		});
		btnNewButton_1_1_1.setIcon(new ImageIcon("C:\\project\\images\\s.png"));
		btnNewButton_1_1_1.setFont(new Font("Tahoma", Font.BOLD, 17));
		btnNewButton_1_1_1.setBounds(206, 68, 127, 30);
		panel.add(btnNewButton_1_1_1);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(Color.LIGHT_GRAY);
		panel_1.setBorder(new LineBorder(new Color(0, 0, 0), 2));
		panel_1.setBounds(217, 487, 1141, 252);
		contentPane.add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblNewLabel_12 = new JLabel("Total Amount:");
		lblNewLabel_12.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_12.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_12.setBounds(615, 21, 139, 31);
		panel_1.add(lblNewLabel_12);
		
		total_amount = new JTextField();
		total_amount.setFont(new Font("Tahoma", Font.PLAIN, 18));
		total_amount.setBounds(764, 21, 121, 31);
		panel_1.add(total_amount);
		total_amount.setColumns(10);
		
		JLabel lblNewLabel_13 = new JLabel("SGST:");
		lblNewLabel_13.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_13.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_13.setBounds(895, 21, 85, 31);
		panel_1.add(lblNewLabel_13);
		
		sgst = new JTextField();
		sgst.setFont(new Font("Tahoma", Font.PLAIN, 18));
		sgst.setBounds(995, 21, 115, 31);
		panel_1.add(sgst);
		sgst.setColumns(10);
		
		JLabel lblNewLabel_14 = new JLabel("CGST:");
		lblNewLabel_14.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_14.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_14.setBounds(895, 62, 90, 32);
		panel_1.add(lblNewLabel_14);
		
		cgst = new JTextField();
		cgst.setFont(new Font("Tahoma", Font.PLAIN, 18));
		cgst.setBounds(995, 62, 115, 32);
		panel_1.add(cgst);
		cgst.setColumns(10);
		
		JLabel lblNewLabel_15 = new JLabel("Discount:");
		lblNewLabel_15.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_15.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_15.setBounds(895, 111, 94, 32);
		panel_1.add(lblNewLabel_15);
		
		discount = new JTextField();
		discount.setFont(new Font("Tahoma", Font.PLAIN, 18));
		discount.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				Integer tamt = Integer.parseInt(total_amount.getText());
				Integer tsgst = Integer.parseInt(sgst.getText());
				Integer tcgst = Integer.parseInt(cgst.getText());
				Integer dis = Integer.parseInt(discount.getText());
				
				Integer totalbill = tamt+ tsgst + tcgst;
				
				totalbill = totalbill - (totalbill * dis)/100;
				
				grand_total.setText(String.valueOf(totalbill));
			}
		});
		discount.setBounds(995, 111, 115, 32);
		panel_1.add(discount);
		discount.setColumns(10);
		
		JLabel lblNewLabel_16 = new JLabel("Grand Total:");
		lblNewLabel_16.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_16.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_16.setBounds(827, 153, 158, 32);
		panel_1.add(lblNewLabel_16);
		
		grand_total = new JTextField();
		grand_total.setFont(new Font("Tahoma", Font.PLAIN, 18));
		grand_total.setBounds(995, 153, 115, 32);
		panel_1.add(grand_total);
		grand_total.setColumns(10);
		
		JButton btnNewButton_5 = new JButton("Add");
		btnNewButton_5.setBackground(Color.GRAY);
		btnNewButton_5.setForeground(new Color(255, 255, 255));
		btnNewButton_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Date c_date = dateChooser.getDate();
				SimpleDateFormat formatter = new SimpleDateFormat("yyyy/MM/dd");
				String date1 = formatter.format(c_date);
				
				
				try
				{
					String sql = "insert into purchase_item (purchase_id, supplier_id, supplier_name, company_name, date, total_amount, sgst, cgst, discount, grand_total) values ( '"+purchase_id.getText()+"' , '"+supplier_id.getText()+"' , '"+supplier_name.getText()+"'  , '"+company_name.getText()+"' , '"+date1+"' , '"+total_amount.getText()+"', '"+sgst.getText()+"', '"+cgst.getText()+"' , '"+discount.getText()+"' , '"+grand_total.getText()+"') ";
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
		btnNewButton_5.setBounds(86, 196, 115, 35);
		panel_1.add(btnNewButton_5);
		
		JButton btnNewButton_6 = new JButton("Update");
		btnNewButton_6.setBackground(Color.GRAY);
		btnNewButton_6.setForeground(new Color(255, 255, 255));
		btnNewButton_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try
				{
					String sql = "update purchase_item set supplier_name = '"+supplier_name.getText()+"' , company_name = '"+company_name.getText()+"' ,  date = '"+dateChooser.getDate()+"' , total_amount = '"+total_amount.getText()+"' ,  sgst = '"+sgst.getText()+"' , cgst = '"+cgst.getText()+"' , discount = '"+discount.getText()+"' , grand_total = '"+grand_total.getText()+"' where purchase_id = '"+purchase_id.getText()+"'  ";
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
		btnNewButton_6.setBounds(278, 196, 121, 35);
		panel_1.add(btnNewButton_6);
		
		JButton btnNewButton_7 = new JButton("Delete");
		btnNewButton_7.setBackground(Color.GRAY);
		btnNewButton_7.setForeground(new Color(255, 255, 255));
		btnNewButton_7.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try
				{
					String sql = "delete from purchase_item where purchase_id = '"+purchase_id.getText()+"' ";
					String result = db.delete(sql);
					JOptionPane.showMessageDialog(null, result);
					
				}
				catch(Exception ex)
				{
					System.out.println(ex.toString());
				}
			}
		});
		btnNewButton_7.setBounds(484, 196, 106, 35);
		panel_1.add(btnNewButton_7);
		
		JButton btnNewButton_1 = new JButton("Clear");
		btnNewButton_1.setBackground(Color.GRAY);
		btnNewButton_1.setForeground(new Color(255, 255, 255));
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				purchase_id.setText("");
				dateChooser.setDate(null);
				supplier_name.setText("");
				company_name.setText("");
				product_name.setText("");
				brand_name.setText("");
				product_price.setText("");
				quantity.setText("");
				total.setText("");
				total_amount.setText("");
				sgst.setText("");
				cgst.setText("");
				discount.setText("");
				grand_total.setText("");
				auto_id();
			}
		});
		btnNewButton_1.setBounds(685, 196, 106, 35);
		panel_1.add(btnNewButton_1);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(217, 363, 1141, 124);
		contentPane.add(scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
		
		auto_id();
	}
}

