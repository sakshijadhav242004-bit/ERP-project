import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.awt.event.ActionEvent;
import com.toedter.calendar.JDateChooser;
import java.awt.Color;
import javax.swing.border.LineBorder;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Stock_Details extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField stock_id;
	private JTextField product_name;
	private JTextField stock_in;
	private JTextField stock_out;
	private JTextField availabel_stock;
	protected JLabel available_stock;
	protected char[] total1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Stock_Details frame = new Stock_Details();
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
          String sql = "select * from stock_details "; 
          st=cn.prepareStatement(sql);
          ResultSet rs=st.executeQuery(sql);
          while(rs.next())
          {
        	  count = Integer.parseInt(rs.getString("stock_id"));
              count++;
              
          }
          var = String.valueOf(count);
          stock_id.setText(String.valueOf(count));
          
          
      }
      catch (Exception ex)
      {
    	  System.out.println(ex.toString());
          
      }
	}

	/**
	 * Create the frame.
	 */
	public Stock_Details() {
		
		Database db = new Database();
		String result = db.Connectdb();
		System.out.println(result);
		
		setTitle("stock_details");
		
		setResizable(false);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1600, 1006);
		contentPane = new JPanel();
		contentPane.setBackground(Color.GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBorder(new LineBorder(Color.DARK_GRAY, 3));
		panel.setBackground(Color.LIGHT_GRAY);
		panel.setBounds(284, 85, 956, 639);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Stock Details");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblNewLabel.setBounds(356, 28, 223, 48);
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Stock_Id:");
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_1.setBounds(326, 126, 108, 42);
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_3 = new JLabel("Product_Name:");
		lblNewLabel_3.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_3.setBounds(292, 197, 142, 36);
		panel.add(lblNewLabel_3);
		
		stock_id = new JTextField();
		stock_id.setFont(new Font("Tahoma", Font.PLAIN, 18));
		stock_id.setBounds(484, 126, 108, 43);
		panel.add(stock_id);
		stock_id.setColumns(10);
		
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
		product_name.setBounds(484, 193, 273, 40);
		panel.add(product_name);
		product_name.setColumns(10);
		
		JLabel lblNewLabel_5 = new JLabel("Stock_In:");
		lblNewLabel_5.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_5.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_5.setBounds(313, 264, 122, 37);
		panel.add(lblNewLabel_5);
		
		JLabel lblNewLabel_6 = new JLabel("Stock_Out:");
		lblNewLabel_6.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_6.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_6.setBounds(304, 332, 130, 35);
		panel.add(lblNewLabel_6);
		
		stock_in = new JTextField();
		stock_in.setFont(new Font("Tahoma", Font.PLAIN, 18));
		stock_in.setBounds(484, 261, 273, 40);
		panel.add(stock_in);
		stock_in.setColumns(10);
		
		stock_out = new JTextField();
		stock_out.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				Integer stock_in1= Integer.parseInt(stock_in.getText());
				Integer stock_out1 = Integer.parseInt(stock_out.getText());
				
				
				
				Integer Total_stock = stock_in1 - stock_out1;
				
				
				availabel_stock.setText(String.valueOf(Total_stock));
				
				Integer deduct_amt = 0;
				if(stock_in1 >= stock_out1)
				{
					Total_stock = stock_in1 - stock_out1;
				}
				else
				{
					Total_stock = 0;
				}
				availabel_stock.setText(String.valueOf(Total_stock));
				
				Integer total_sal = stock_in1 - stock_out1;
				
				
				
				
				
			}
		});
		stock_out.setFont(new Font("Tahoma", Font.PLAIN, 18));
		stock_out.setBounds(484, 327, 273, 40);
		panel.add(stock_out);
		stock_out.setColumns(10);
		
		JButton btnNewButton_2 = new JButton("DELETE");
		btnNewButton_2.setForeground(new Color(255, 255, 255));
		btnNewButton_2.setBackground(new Color(128, 128, 128));
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try
				{
					String sql = "delete from stock_details where stock_id = '"+stock_id.getText()+"' ";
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
		btnNewButton_2.setBounds(427, 533, 113, 37);
		panel.add(btnNewButton_2);
		
		JButton btnNewButton_4 = new JButton("VIEW");
		btnNewButton_4.setForeground(new Color(255, 255, 255));
		btnNewButton_4.setBackground(new Color(128, 128, 128));
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				

				View_Stock_Details obj = new View_Stock_Details();
				obj.setVisible(true);
			}
		});
		btnNewButton_4.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton_4.setBounds(752, 533, 113, 37);
		panel.add(btnNewButton_4);
		
		JButton btnNewButton_5 = new JButton("Exit");
		btnNewButton_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Home_Page obj = new Home_Page();
				obj.setVisible(true);
				
				
			}
		});
		btnNewButton_5.setIcon(new ImageIcon("C:\\project\\images\\exit.jpg"));
		btnNewButton_5.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton_5.setBounds(732, 35, 133, 37);
		panel.add(btnNewButton_5);
		
		JButton btnNewButton = new JButton("ADD");
		btnNewButton.setForeground(new Color(255, 255, 255));
		btnNewButton.setBackground(new Color(128, 128, 128));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try
				{
					String sql = "insert into stock_details (stock_id, product_name, stock_in, stock_out, availabel_stock) values('"+stock_id.getText()+"' , '"+product_name.getText()+"' , '"+stock_in.getText()+"' ,'"+stock_out.getText()+"', '"+availabel_stock.getText()+"' )";
					String result = db.Insert(sql);
					JOptionPane.showMessageDialog(null, result);
					
				} 
				catch(Exception ex) {
					System.out.println(ex.toString());
				}

				
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton.setBounds(86, 533, 113, 37);
		panel.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("UPDATE");
		btnNewButton_1.setForeground(new Color(255, 255, 255));
		btnNewButton_1.setBackground(new Color(128, 128, 128));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try
				{
					String sql = "update stock_details set stock_id ='"+stock_id.getText()+"' , product_name ='"+product_name.getText()+"' ,  stock_in ='"+stock_in.getText()+"' , stock_out='"+stock_out.getText()+"', availabel_stock='"+availabel_stock.getText()+"'  where stock_id = '"+stock_id.getText()+"' ";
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
		btnNewButton_1.setBounds(252, 533, 113, 37);
		panel.add(btnNewButton_1);
		
		JButton btnNewButton_3 = new JButton("CLEAR");
		btnNewButton_3.setForeground(new Color(255, 255, 255));
		btnNewButton_3.setBackground(new Color(128, 128, 128));
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				stock_id.setText("");
				product_name.setText("");
				stock_in.setText("");
				stock_out.setText("");
				availabel_stock.setText("");
			}
		});
		btnNewButton_3.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton_3.setBounds(589, 533, 122, 37);
		panel.add(btnNewButton_3);
		
		JLabel lblNewLabel_7 = new JLabel("Availabel Stock:");
		lblNewLabel_7.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_7.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_7.setBounds(292, 401, 142, 37);
		panel.add(lblNewLabel_7);
		
		availabel_stock = new JTextField();
		availabel_stock.setFont(new Font("Tahoma", Font.PLAIN, 18));
		availabel_stock.setBounds(484, 397, 273, 41);
		panel.add(availabel_stock);
		availabel_stock.setColumns(10);
		
		JButton btnNewButton_5_1 = new JButton("Search");
		btnNewButton_5_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String Stock_id = stock_id.getText();

				try

				  {
					  Connection cn = null;
					  Statement st = null;
					  
					    
				      Class.forName("com.mysql.jdbc.Driver");
				      cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
				      st=cn.createStatement();
				      String sql = "select * from stock_details where stock_id = '"+Stock_id+"' "; 
				      ResultSet rs=st.executeQuery(sql);
				      while(rs.next())
				      {
				    	  
				          product_name.setText(rs.getString("product_name"));
				          stock_in.setText(rs.getString("stock_in"));
				          stock_out.setText(rs.getString("stock_out"));
				          availabel_stock.setText(rs.getString("availabel_stock"));
				         
				       }
				      
				  }
				  catch (Exception ex)
				  {
					  System.out.println(ex.toString());
				      
				  }


			}
		});
		btnNewButton_5_1.setIcon(new ImageIcon("C:\\project\\images\\s.png"));
		btnNewButton_5_1.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton_5_1.setBounds(624, 129, 133, 37);
		panel.add(btnNewButton_5_1);
		
		auto_id();
	}
}
