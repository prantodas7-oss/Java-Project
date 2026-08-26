package GUI;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Files.FileIO;
 
public class LoginPage extends JFrame implements ActionListener,MouseListener{
	Font font20 = new Font("Times New Roman",Font.PLAIN,20);
	Font font25 = new Font("Times New Roman",Font.PLAIN,25);
	Font font30 = new Font("Times New Roman",Font.PLAIN,30);
	JLabel userlabel, passlabel;
	JTextField userTextField;
	JPasswordField userPassField;
	JButton loginBtn, registerBtn;
	JComboBox options;
	public LoginPage(){
		super("Optimus Travels");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(800,533);
		this.setLocation(300,100);
		this.setLayout(null);
		//Username & the box 
		userlabel = new JLabel("User Name");
		userlabel.setBounds(300,140,200,30);
		userlabel.setFont(font25);
		userlabel.setForeground(new Color(105, 105, 105));
		this.add(userlabel);
		userTextField = new JTextField();
		userTextField.setBounds(300,180,200,30);
		userTextField.setFont(font25);
		userTextField.setBackground(new Color(255, 255, 255, 200));
		userTextField.setForeground(Color.BLACK);
		userTextField.setOpaque(true);//for semiTransparent
		this.add(userTextField);
		//PassName & the box
		passlabel = new JLabel("Password");
		passlabel.setBounds(300,220,200,30);
		passlabel.setFont(font25);
		passlabel.setForeground(new Color(105, 105, 105));
		this.add(passlabel);
		userPassField = new JPasswordField();
		userPassField.setBounds(300,260,200,30);
		userPassField.setFont(font25);
		userPassField.setEchoChar('*');
		userPassField.setBackground(new Color(255, 255, 255, 200));
		userPassField.setForeground(Color.BLACK);
		userPassField.setOpaque(true);//for semiTransparent
		this.add(userPassField);
		//for Login Btn
		loginBtn = new JButton("Login");
		loginBtn.setBounds(300,300,200,30);
		loginBtn.setFont(font25);
		loginBtn.setBackground(Color.BLUE);
		loginBtn.setForeground(Color.WHITE);
		loginBtn.addActionListener(this);
		loginBtn.addMouseListener(this);
		this.add(loginBtn);

		//for register Btn
		registerBtn = new JButton("Register");
		registerBtn.setBounds(300,340,200,30);
		registerBtn.setFont(font25);
		registerBtn.setBackground(Color.GREEN);
		registerBtn.setForeground(Color.WHITE);
		registerBtn.addActionListener(this);
		registerBtn.addMouseListener(this);
		this.add(registerBtn);

		// options = new JComboBox(new String[]{"Air","Road","Boat"});
		// options.setBounds(0,0,200,30);
		// this.add(options);

		//for Background image
		JLabel bgImage = new JLabel(new ImageIcon("./images/new.png"));
		bgImage.setBounds(0,0, 800,533);
		this.add(bgImage);
		
		this.setIconImage(new ImageIcon("./images/GL.png").getImage());
		this.setVisible(true);
	}
	 public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginBtn) {
			//System.out.println(options.getSelectedItem());
            /*String name = "sujoy";
            String password = "1234";*/
 
            String userName = userTextField.getText();
            String userPass = String.valueOf(userPassField.getPassword()); // Use getPassword()
 
            if (FileIO.checkUser(userName,userPass)) {
                JOptionPane.showMessageDialog(this, "Welcome " + userTextField.getText());
				TransportationManagement tm = new TransportationManagement();
				this.setVisible(false);
            } else {
                JOptionPane.showMessageDialog(this, "Invalid User Name or Password", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == registerBtn) {
            JOptionPane.showMessageDialog(this, "Register Clicked", "New User", JOptionPane.WARNING_MESSAGE);
			RegisterPage rgp = new RegisterPage();
			this.setVisible(false);
        }
    }
	public void mouseExited(MouseEvent e) {
        if (e.getSource() == loginBtn) {
            loginBtn.setBackground(Color.BLUE);
            loginBtn.setForeground(Color.WHITE);
        }
        if (e.getSource() == registerBtn) {
            registerBtn.setBackground(Color.GREEN);
            registerBtn.setForeground(Color.WHITE);
        }
    }
 
    public void mouseEntered(MouseEvent e) {
        if (e.getSource() == loginBtn) {
            loginBtn.setBackground(Color.WHITE);
            loginBtn.setForeground(Color.BLACK);
        }
        if (e.getSource() == registerBtn) {
            registerBtn.setBackground(Color.WHITE);
            registerBtn.setForeground(Color.BLACK);
        }
    }
 
    public void mousePressed(MouseEvent e) {
        if (e.getSource() == loginBtn) {
            loginBtn.setBackground(Color.WHITE);
            loginBtn.setForeground(Color.BLUE);
        }
        if (e.getSource() == registerBtn) {
            registerBtn.setBackground(Color.WHITE);
            registerBtn.setForeground(Color.GREEN);
        }
    }
 
    public void mouseReleased(MouseEvent e) {}
    public void mouseClicked(MouseEvent e) {}
}