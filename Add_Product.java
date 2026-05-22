

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants; 
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.JSpinner;
import javax.swing.JCheckBox;
import com.toedter.calendar.JDateChooser;
import com.toedter.calendar.JCalendar;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Add_Product extends JFrame {

	private JPanel contentPane;
	private JTextField product_name;
	private JTextField product_id;
	private JTextField product_size;
	private JTextField brand_name;
	private JTextField product_price;
	private JTextField gst;
	private JTextField total;
	private JTextField quantity;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Add_Product frame = new Add_Product();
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
          String sql = "select * from add_product "; 
          st=cn.prepareStatement(sql);
          ResultSet rs=st.executeQuery(sql);
          while(rs.next())
          {
        	  count = Integer.parseInt(rs.getString("product_id"));
              count++;
              
          }
          var = String.valueOf(count);
          product_id.setText(String.valueOf(count));
          
          
      }
      catch (Exception ex)
      {
    	  System.out.println(ex.toString());
          
      }
	}

	/**
	 * Create the frame.
	 */
	public Add_Product() {
		
		Database db = new Database();
		String result = db.Connectdb();
		System.out.println(result);
		
		
		
		setResizable(false);
		setTitle("Product_Details");
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 130, 1601, 878);
		contentPane = new JPanel();
		contentPane.setBackground(Color.GRAY);
		contentPane.setForeground(new Color(0, 0, 128));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(Color.LIGHT_GRAY);
		panel.setBorder(new LineBorder(Color.DARK_GRAY, 6, true));
		panel.setBounds(323, 92, 905, 621);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JDateChooser date = new JDateChooser();
		date.setBounds(616, 130, 258, 39);
		panel.add(date);
		
		JLabel lblNewLabel = new JLabel("Product_ID:");
		lblNewLabel.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel.setBounds(19, 130, 130, 39);
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("GST%");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_1.setBounds(451, 331, 145, 39);
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Product_Name:");
		lblNewLabel_2.setBackground(new Color(255, 255, 255));
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_2.setBounds(19, 194, 130, 39);
		panel.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Brand_Name:");
		lblNewLabel_3.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_3.setBounds(19, 332, 130, 39);
		panel.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Product_Price:");
		lblNewLabel_4.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_4.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_4.setBounds(466, 264, 130, 39);
		panel.add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("Quantity:");
		lblNewLabel_5.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_5.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_5.setBounds(20, 407, 129, 39);
		panel.add(lblNewLabel_5);
		
		JLabel lblNewLabel_6 = new JLabel("Total:");
		lblNewLabel_6.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_6.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_6.setBounds(461, 406, 145, 39);
		panel.add(lblNewLabel_6);
		
		JLabel lblNewLabel_7 = new JLabel("Manufactured Date:");
		lblNewLabel_7.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_7.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_7.setBounds(427, 129, 169, 39);
		panel.add(lblNewLabel_7);
		
		JLabel lblNewLabel_8 = new JLabel("Expiry_Date:");
		lblNewLabel_8.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_8.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_8.setBounds(437, 193, 159, 39);
		panel.add(lblNewLabel_8);
		
		JLabel lblNewLabel_9 = new JLabel("Product_Size:");
		lblNewLabel_9.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_9.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_9.setBounds(19, 265, 130, 39);
		panel.add(lblNewLabel_9);
		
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
		product_name.setFont(new Font("Tahoma", Font.PLAIN, 18));
		product_name.setBounds(159, 196, 258, 39);
		panel.add(product_name);
		product_name.setColumns(10);
		
		product_id = new JTextField();
		product_id.setFont(new Font("Tahoma", Font.PLAIN, 18));
		product_id.setBounds(159, 132, 96, 39);
		panel.add(product_id);
		product_id.setColumns(10);
		
		product_size = new JTextField();
		product_size.setFont(new Font("Tahoma", Font.PLAIN, 18));
		product_size.setBounds(163, 268, 258, 39);
		panel.add(product_size);
		product_size.setColumns(10);
		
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
		brand_name.setFont(new Font("Tahoma", Font.PLAIN, 18));
		brand_name.setBounds(163, 335, 258, 39);
		panel.add(brand_name);
		brand_name.setColumns(10);
		
		product_price = new JTextField();
		product_price.setFont(new Font("Tahoma", Font.PLAIN, 18));
		product_price.setBounds(616, 267, 258, 39);
		panel.add(product_price);
		product_price.setColumns(10);
		
		gst = new JTextField();
		gst.setFont(new Font("Tahoma", Font.PLAIN, 18));
		gst.setBounds(616, 334, 258, 39);
		panel.add(gst);
		gst.setColumns(10);
		
		total = new JTextField();
		total.setFont(new Font("Tahoma", Font.PLAIN, 18));
		total.setBounds(616, 407, 258, 39);
		panel.add(total);
		total.setColumns(10);
		
		JButton btnNewButton_2 = new JButton("DELETE");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
				try
				{
					String sql = "delete from add_product where product_id = '"+product_id.getText()+"' ";
					String result = db.delete(sql);
					JOptionPane.showMessageDialog(null, result);
					
				}
				catch(Exception ex)
				{
					System.out.println(ex.toString());
				}
			}
		});
		btnNewButton_2.setForeground(new Color(255, 255, 255));
		btnNewButton_2.setBackground(new Color(124, 124, 124));
		btnNewButton_2.setFont(new Font("Dialog", Font.BOLD, 20));
		btnNewButton_2.setBounds(369, 549, 130, 39);
		panel.add(btnNewButton_2);
		
		JLabel lblNewLabel_10 = new JLabel("Add Product");
		lblNewLabel_10.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblNewLabel_10.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_10.setBounds(310, 32, 256, 47);
		panel.add(lblNewLabel_10);
		
		JButton btnNewButton_6 = new JButton("VIEW");
		btnNewButton_6.setBackground(new Color(124, 124, 124));
		btnNewButton_6.setForeground(new Color(255, 255, 255));
		btnNewButton_6.setFont(new Font("Dialog", Font.BOLD, 20));
		btnNewButton_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				View_Add_Products obj = new View_Add_Products();
				obj.setVisible(true);
			}
		});
		btnNewButton_6.setBounds(716, 549, 130, 39);
		panel.add(btnNewButton_6);
		
		JButton btnNewButton_4 = new JButton("Exit");
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Home_Page obj = new Home_Page();
				obj.setVisible(true);
			}
		});
		btnNewButton_4.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton_4.setIcon(new ImageIcon("C:\\project\\images\\exit.jpg"));
		btnNewButton_4.setBounds(769, 39, 105, 39);
		panel.add(btnNewButton_4);
		
		JLabel lblNewLabel_11 = new JLabel("Category:");
		lblNewLabel_11.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_11.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_11.setBounds(31, 477, 104, 30);
		panel.add(lblNewLabel_11);
		
		JComboBox Category = new JComboBox();
		Category.setFont(new Font("Tahoma", Font.PLAIN, 18));
		Category.setModel(new DefaultComboBoxModel(new String[] {"category", "Dairy", "Staples", "Packaged", "Bevarages", "Personal Care", "Home Care"}));
		Category.setBounds(163, 474, 130, 39);
		panel.add(Category);
		
		JDateChooser e_date = new JDateChooser();
		e_date.setBounds(616, 196, 258, 39);
		panel.add(e_date);
		
		JButton btnNewButton = new JButton("ADD");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Date c_date = date.getDate();
				SimpleDateFormat formatter = new SimpleDateFormat("yyyy/MM/dd");
				String date1 = formatter.format(c_date);
				
				Date f_date = e_date.getDate();
				SimpleDateFormat formatter1 = new SimpleDateFormat("yyyy/MM/dd");
                String date2 = formatter.format(f_date);
				
				try
				{
					String sql = "insert into add_product (product_id, product_name, product_size, brand_name, manufactured_date, expiry_date, product_price, gst, total, category, quantity) values('"+product_id.getText()+"' , '"+product_name.getText()+"' , '"+product_size.getText()+"' , '"+brand_name.getText()+"' , '"+date1+"' ,'"+date2+"' ,  '"+product_price.getText()+"' , '"+gst.getText()+"' , '"+total.getText()+"' , '"+Category.getSelectedItem()+"', '"+quantity.getText()+"' )";
					String result = db.Insert(sql);
					JOptionPane.showMessageDialog(null, result);
					
				} 
				catch(Exception ex) {
					System.out.println(ex.toString());
				}
					
			}
		});
		btnNewButton.setForeground(Color.WHITE);
		btnNewButton.setFont(new Font("Dialog", Font.BOLD, 20));
		btnNewButton.setBackground(new Color(128, 128, 128));
		btnNewButton.setBounds(31, 549, 118, 39);
		panel.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("UPDATE");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Date c_date = date.getDate();
				SimpleDateFormat formatter = new SimpleDateFormat("yyyy/MM/dd");
				String date1 = formatter.format(c_date);
				
				Date f_date = e_date.getDate();
				SimpleDateFormat formatter1 = new SimpleDateFormat("yyyy/MM/dd");
                String date2 = formatter.format(f_date);
				
				try
				{
					String sql = "update add_product set product_id ='"+product_id.getText()+"' , product_name ='"+product_name.getText()+"' , product_size ='"+product_size.getText()+"' , brand_name ='"+brand_name.getText()+"' , manufactured_date ='"+date1+"' , expiry_date ='"+date2+"' , product_price='"+product_price.getText()+"' , gst ='"+gst.getText()+"' , total='"+total.getText()+"', quantity='"+quantity.getText()+"',category='"+Category.getSelectedItem()+"'  where product_id = '"+product_id.getText()+"' ";
					String result = db.update(sql);
					JOptionPane.showMessageDialog(null, result);
					
					
				} 
				catch(Exception ex)
				{
					System.out.println(ex.toString());
				}
			}
		});
		btnNewButton_1.setForeground(Color.WHITE);
		btnNewButton_1.setFont(new Font("Dialog", Font.BOLD, 20));
		btnNewButton_1.setBackground(new Color(124, 124, 124));
		btnNewButton_1.setBounds(185, 549, 130, 39);
		panel.add(btnNewButton_1);
		
		JButton btnNewButton_5 = new JButton("CLEAR");
		btnNewButton_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				product_id.setText("");
				product_name.setText("");
				product_size.setText("");
				brand_name.setText("");
				date.setDate(null);
				e_date.setDate(null);
				product_price.setText("");
				gst.setText("");
				total.setText("");
			    quantity.setText("");
			    Category.setSelectedItem("category");
				auto_id();

			}
		});
		btnNewButton_5.setForeground(Color.WHITE);
		btnNewButton_5.setFont(new Font("Dialog", Font.BOLD, 20));
		btnNewButton_5.setBackground(new Color(124, 124, 124));
		btnNewButton_5.setBounds(541, 549, 130, 39);
		panel.add(btnNewButton_5);
		
		quantity = new JTextField();
		quantity.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				Integer qty = Integer.parseInt(quantity.getText());
				Integer price = Integer.parseInt(product_price.getText());
				
				
				Integer total1 = qty * price;
				
				total.setText(String.valueOf(total1));
			}
		});
		
				
				
			
		quantity.setFont(new Font("Tahoma", Font.PLAIN, 18));
		quantity.setBounds(163, 415, 134, 30);
		panel.add(quantity);
		quantity.setColumns(10);
		
		JButton btnNewButton_4_1 = new JButton("Search");
		btnNewButton_4_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String Product_id = product_id.getText();

				try
				  {
					  Connection cn = null;
					  Statement st = null;
					  
					    
				      Class.forName("com.mysql.jdbc.Driver");
				      cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
				      st=cn.createStatement();
				      String sql = "select * from add_product where product_id = '"+Product_id+"' "; 
				      st=cn.prepareStatement(sql);
				      ResultSet rs=st.executeQuery(sql);
				      
				      while(rs.next())
				      {
				          product_name.setText(rs.getString("product_name"));
				          product_size.setText(rs.getString("product_size"));
				          brand_name.setText(rs.getString("brand_name"));
				          //date.setDate(rs.getString("manufactured_date"));
				          //e_date.setDate(rs.getString("expiry_date"));
				          product_price.setText(rs.getString("product_price"));
				          gst.setText(rs.getString("gst"));
				          total.setText(rs.getString("total"));
				          Category.setSelectedItem(rs.getObject("category"));
				          quantity.setText(rs.getString("quantity"));
				          
				      }
				      
				  }
				  catch (Exception ex)
				  {
					  System.out.println(ex.toString());
				      
				  }


			}
		});
		btnNewButton_4_1.setIcon(new ImageIcon("C:\\project\\images\\s.png"));
		btnNewButton_4_1.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton_4_1.setBounds(265, 130, 152, 39);
		panel.add(btnNewButton_4_1);
		
		
		
		auto_id();
	}
}


