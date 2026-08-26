package GUI;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Entity.*;
import EntityList.*;
import Files.FileIO;
 
public class RegisterPage extends JFrame implements ActionListener{
	Font font20 = new Font("Times New Roman",Font.PLAIN,20);
	Font font25 = new Font("Times New Roman",Font.PLAIN,25);
	Font font30 = new Font("Times New Roman",Font.PLAIN,30);
	JLabel userlabel, passlabel, phonenumberlabel, citylabel;
	JTextField userTextField,phonenumberTextField,cityTextField;
	JPasswordField userPassField;
	JButton registerBtn, backBtn;
	AdminsList adminsList = new AdminsList(1000);
	public RegisterPage(){
		super("Register Page");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(800,533);
		this.setLocation(300,100);
		this.setLayout(null);

		//Username & the box
		userlabel = new JLabel("User Name");
		userlabel.setBounds(300,100,200,30);
		userlabel.setFont(font25);
		userlabel.setForeground(new Color(0, 0, 0));
		this.add(userlabel);
		userTextField = new JTextField();
		userTextField.setBounds(300,130,200,30);
		userTextField.setFont(font25);
		userTextField.setBackground(new Color(255, 255, 255, 200));
		userTextField.setForeground(Color.BLACK);
		userTextField.setOpaque(true);//for semiTransparent
		this.add(userTextField);

	    //PassName & the box
		passlabel = new JLabel("Password");
		passlabel.setBounds(300,160,200,30);
		passlabel.setFont(font25);
		passlabel.setForeground(new Color(0, 0, 0));
		this.add(passlabel);
		userPassField = new JPasswordField();
		userPassField.setBounds(300,190,200,30);
		userPassField.setFont(font25);
		userPassField.setEchoChar('*');
		userPassField.setBackground(new Color(255, 255, 255, 200));
		userPassField.setForeground(Color.BLACK);
		userPassField.setOpaque(true);//for semiTransparent
		this.add(userPassField);

		//Phonenumber & the box
		phonenumberlabel= new JLabel("Phone Number");
		phonenumberlabel.setBounds(300,220,200,30);
		phonenumberlabel.setFont(font25);
		phonenumberlabel.setForeground(new Color(0,0 ,0 ));
		this.add(phonenumberlabel);
		phonenumberTextField = new JTextField();
		phonenumberTextField.setBounds(300,250,200,30);
		phonenumberTextField.setFont(font25);
		phonenumberTextField.setBackground(new Color(255, 255, 255, 200));
		phonenumberTextField.setForeground(Color.BLACK);
		phonenumberTextField.setOpaque(true);//for semiTransparent
		this.add(phonenumberTextField);

		//City & the box
		citylabel = new JLabel("City");
		citylabel.setBounds(300,280,200,30);
		citylabel.setFont(font25);
		citylabel.setForeground(new Color(0, 0, 0));
		this.add(citylabel);
		cityTextField = new JTextField();
		cityTextField.setBounds(300,310,200,30);
		cityTextField.setFont(font25);
		cityTextField.setBackground(new Color(255, 255, 255, 200));
		cityTextField.setForeground(Color.BLACK);
		cityTextField.setOpaque(true);//for semiTransparent
		this.add(cityTextField);

		//Register Button
		registerBtn = new JButton("Register");
		registerBtn.setBounds(300,400,200,30);
		registerBtn.setFont(font25);
		registerBtn.setBackground(Color.GREEN);
		registerBtn.setForeground(Color.WHITE);
		registerBtn.addActionListener(this);
		this.add(registerBtn);
		//Back Button
		backBtn = new JButton("Back");
		backBtn.setBounds(300,450,200,30);
		backBtn.setFont(font25);
		backBtn.setBackground(Color.RED);
		backBtn.setForeground(Color.WHITE);
		backBtn.addActionListener(this);
		this.add(backBtn);

	    //for Background image
		JLabel bgImage = new JLabel(new ImageIcon("./images/Reg.png"));
		bgImage.setBounds(0,0, 800,533);
		this.add(bgImage);
		
		this.setIconImage(new ImageIcon("./images/GL.png").getImage());
		this.setVisible(true);
	}
		public void actionPerformed(ActionEvent e) {
        if (e.getSource() == registerBtn) {
           System.out.println("REGISTER CLICKED");
		   if(!userTextField.getText().isEmpty() && !userPassField.getText().isEmpty()
				&& !phonenumberTextField.getText().isEmpty() && !cityTextField.getText().isEmpty()){
				   
				   JOptionPane.showMessageDialog(this, "Registration successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
				   Admins a = new Admins(userTextField.getText(), userPassField.getText(), phonenumberTextField.getText(), 
				   cityTextField.getText());
				   adminsList.insertAdmins(a);
				   FileIO.writeAdminsInFile(a);
				   
				}
				else{
					JOptionPane.showMessageDialog(this,"Enter All Data first");
				}
		}
		if(e.getSource() == backBtn){
			System.out.println("BACK BUTTON CLICKED");
			LoginPage lp = new LoginPage();
			this.setVisible(false);
		}
	}
}
