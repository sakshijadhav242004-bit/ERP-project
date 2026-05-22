

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;



import net.proteanit.sql.DbUtils;

import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.awt.event.ActionEvent;
import java.awt.Font;
import javax.swing.JScrollPane;
import javax.swing.ImageIcon;
import java.awt.Color;

public class View_Add_Products extends JFrame {

	private JPanel contentPane;
	private JTable table;
	private JScrollPane scrollPane;
	private JScrollPane scrollPane_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					View_Add_Products frame = new View_Add_Products();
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
	
	protected void fetch()
	{
		try
		{
			Connection cn = null;
			Statement st = null;
			PreparedStatement pst=null;
			Class.forName("com.mysql.jdbc.Driver");
            cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bazar_management_system","root","root");
            String sql = "select * from add_product ";
            pst=cn.prepareStatement(sql);
            ResultSet rs=pst.executeQuery(sql);
            
            table.setModel((DbUtils.resultSetToTableModel(rs)));
		}
		catch(Exception ex)
            {
			   JOptionPane.showInternalMessageDialog(null, ex.toString());
			}
	}
	public View_Add_Products() {
		
		Database db = new Database();
		String result = db.Connectdb();
		System.out.println(result); 
		
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1600, 965);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(192, 192, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(416, 164, 726, 409);
		contentPane.add(scrollPane_1);
		
		JScrollPane scrollPane_2 = new JScrollPane();
		scrollPane_1.setViewportView(scrollPane_2);
		
		table = new JTable();
		scrollPane_2.setViewportView(table);
		
		fetch();
		

		
		
		JButton btnNewButton = new JButton("Exit");
		btnNewButton.setIcon(new ImageIcon("C:\\project\\images\\exit.jpg"));
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Add_Product obj = new Add_Product();
				obj.setVisible(true);
			}
		});
		btnNewButton.setBounds(1185, 59, 124, 39);
		contentPane.add(btnNewButton);
	}
}
