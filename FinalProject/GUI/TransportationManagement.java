package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Entity.*;
import EntityList.*;
import Files.FileIO;

public class TransportationManagement extends JFrame implements ActionListener,MouseListener {
 Font titleFont = new Font("Times New Roman",Font.BOLD,30);
 Font font15 = new Font("Times New Roman",Font.BOLD,15);
 Font font20 = new Font("Times New Roman",Font.BOLD,20);
 
  JTextField packageIdTextField,transportSystemTextField,passengerNameTextField,
    totalGuestCountTextField,destinationTextField,startDateTextField,
    endDateTextField,tourGuidedIncludedTextField,priceTextField;
	
	JComboBox typeComboBox,tgiCombobox;

 JTextField searchTextField,deleteTextField;
 JTextArea display;
 
 
 JButton addButton,updateButton,searchButton,deleteButton,clearButton,showAllButton,backButton;
 TransportList transportList = new TransportList(1000);
 
 public TransportationManagement(){
  super("TransportationManagement");
  this.setDefaultCloseOperation(EXIT_ON_CLOSE);
  this.setSize(1000,700); //width, height
  this.setLocation(100,10); //X, Y
  this.getContentPane().setBackground(new Color(218,232,252));
  this.setLayout(null);
  

  //===========DEMO DATA=================
     FileIO.loadTransportsFromFile(transportList);
     


  //============= Title ===========
  JLabel title = new JLabel("Transport Management System");
  title.setBounds(280,5,500,50); //X,Y,W,H
  title.setFont(titleFont);
  //=========== Sub Title ==========
  JLabel subTitle = new JLabel("TRANSPORTATION INFORMATIONS: ");
  subTitle.setBounds(250,45,500,50); //X,Y,W,H
  subTitle.setFont(new Font("Cambria",Font.BOLD,19));
  
  
  //////////////////////////////////////////////////////////////////////////////
  //---------------------- LEFT SIDE COMPONENTS ------------------------------//
  //////////////////////////////////////////////////////////////////////////////
  
  //============Transport Entry Form ===========
  int top = 60;
  int gap = 25;
  //============Package ID Entry  ===========
  JLabel packageIdLabel = new JLabel("Package ID");
  packageIdLabel.setBounds(20,top,200,30); //X,Y,W,H
  packageIdLabel.setFont(font15);
  //packageIdLabel.setForeground(new Color(105, 105, 105));
  
  packageIdTextField = new JTextField();
  packageIdTextField.setBounds(20,top+=gap,200,30); //X,Y,W,H
  packageIdTextField.setFont(font15);
  
  //============Transport System Entry  ===========
  JLabel transportSystemLabel = new JLabel("Transport System");
  transportSystemLabel.setBounds(20,top+=gap,200,30); //X,Y,W,H
  transportSystemLabel.setFont(font15);
  //transportSystemLabel.setForeground(new Color(105, 105, 105));
  
  transportSystemTextField = new JTextField();
  /*transportSystemTextField.setBounds(20,top+=gap,200,30); //X,Y,W,H
  transportSystemTextField.setFont(font15);*/
  
  	typeComboBox = new JComboBox( new String[]{"FLIGHT","HELICOPTER","JET","BUS","BIKE","CAR","FERRY","CRUISE"} );
	typeComboBox.setBounds(20,top+=gap,200,30); //X,Y,W,H
	typeComboBox.setFont(font15);
	this.add(typeComboBox);
  
  //============Passenger Name Entry  ===========
  JLabel passengerNameLabel = new JLabel("Passenger Name");
  passengerNameLabel.setBounds(20,top+=gap,200,30); //X,Y,W,H
  passengerNameLabel.setFont(font15); 
  //passengerNameLabel.setForeground(new Color(105, 105, 105));
  
  passengerNameTextField = new JTextField();
  passengerNameTextField.setBounds(20,top+=gap,200,30); //X,Y,W,H
  passengerNameTextField.setFont(font15);
  
  //============Total Guest Count Entry  ===========
  JLabel totalGuestCountLabel = new JLabel("Total Guest Count");
  totalGuestCountLabel.setBounds(20,top+=gap,200,30); //X,Y,W,H
  totalGuestCountLabel.setFont(font15);
  //totalGuestCountLabel.setForeground(new Color(105, 105, 105));
  
  totalGuestCountTextField = new JTextField();
  totalGuestCountTextField.setBounds(20,top+=gap,200,30); //X,Y,W,H
  totalGuestCountTextField.setFont(font15);
  
  //============Destination Entry  ===========
  JLabel destinationLabel = new JLabel("Destination");
  destinationLabel.setBounds(20,top+=gap,200,30); //X,Y,W,H
  destinationLabel.setFont(font15);
  //destinationLabel.setForeground(new Color(105, 105, 105));
  
  destinationTextField = new JTextField();
  destinationTextField.setBounds(20,top+=gap,200,30); //X,Y,W,H
  destinationTextField.setFont(font15);
  
  //============Start Date Entry  ===========

JLabel startDateLabel = new JLabel("Start Date");
  startDateLabel.setBounds(20,top+=gap,200,30); //X,Y,W,H
  startDateLabel.setFont(font15);
 ////startDateLabel.setForeground(new Color(105, 105, 105));
 
  
  startDateTextField = new JTextField();
  startDateTextField.setBounds(20,top+=gap,200,30); //X,Y,W,H
  startDateTextField.setFont(font15);
  
  //============End Date Entry  ===========
  JLabel endDateLabel = new JLabel("End Date");
  endDateLabel.setBounds(20,top+=gap,200,30); //X,Y,W,H
  endDateLabel.setFont(font15);
  //endDateLabel.setForeground(new Color(105, 105, 105));
  
  endDateTextField = new JTextField();
  endDateTextField.setBounds(20,top+=gap,200,30); //X,Y,W,H
  endDateTextField.setFont(font15);
  
  //============TourGuide Included Entry  ===========
  JLabel tourGuidedIncludedLabel = new JLabel("Tour Guide Included");
  tourGuidedIncludedLabel.setBounds(20,top+=gap,200,30); //X,Y,W,H
  tourGuidedIncludedLabel.setFont(font15);
  //tourGuidedIncludedLabel.setForeground(new Color(105, 105, 105));
  
  tourGuidedIncludedTextField = new JTextField();
  //tourGuidedIncludedTextField.setBounds(20,top+=gap,200,30); //X,Y,W,H
  //tourGuidedIncludedTextField.setFont(font15);
  
    tgiCombobox = new JComboBox( new String[]{"YES","NO"} );
	tgiCombobox.setBounds(20,top+=gap,200,30); //X,Y,W,H
	tgiCombobox.setFont(font15);
	this.add(tgiCombobox);
  
  
  //============Price Entry  ===========
  JLabel priceLabel = new JLabel("Cost");
  priceLabel.setBounds(20,top+=gap,200,30); //X,Y,W,H
  priceLabel.setFont(font15);
  //priceLabel.setForeground(new Color(105, 105, 105));
  
  priceTextField = new JTextField();
  priceTextField.setBounds(20,top+=gap,200,30); //X,Y,W,H
  priceTextField.setFont(font15);
  
  //============Transport Entry  Buttons===========
  addButton = new JButton("ADD");
  addButton.setBounds(20,top+=(gap+20),200,30); //X,Y,W,H
  addButton.setBackground(Color.GREEN);
  addButton.setFont(font15);
  addButton.addActionListener(this);
  
  
  updateButton = new JButton("UPDATE");
  updateButton.setBounds(20,top+=(gap+20),200,30); //X,Y,W,H
  updateButton.setBackground(Color.BLUE);
  updateButton.setForeground(Color.WHITE);
  updateButton.setFont(font15);
  updateButton.addActionListener(this);
  
  
  //============RIGHT SIDE COMPONENTS=========
  top = 120;
  gap = 40;
  
  //============Transport Search Entry  ===========
  JLabel searchLabel = new JLabel("Search By Package ID");
  searchLabel.setBounds(750,top,200,30); //X,Y,W,H
  searchLabel.setFont(font15);
  //searchLabel.setForeground(new Color(105, 105, 105));
  
  searchTextField = new JTextField();
  searchTextField.setBounds(750,top+=gap,200,30); //X,Y,W,H
  searchTextField.setFont(font15);
  
  searchButton = new JButton("SEARCH");
  searchButton.setBounds(750,top+=gap,200,30); //X,Y,W,H
  searchButton.setBackground(Color.YELLOW);
  searchButton.setForeground(Color.BLACK);
  searchButton.setFont(font15);
  searchButton.addActionListener(this);
  searchButton.addMouseListener(this);
  
  
  //============Transport Delete Entry  ===========
  JLabel deleteLabel = new JLabel("Delete By Package ID");
  deleteLabel.setBounds(750,top+=gap,250,30); //X,Y,W,H
  deleteLabel.setFont(font15);
  //deleteLabel.setForeground(new Color(105, 105, 105));
  
  deleteTextField = new JTextField();
  deleteTextField.setBounds(750,top+=gap,200,30); //X,Y,W,H
  deleteTextField.setFont(font15);
  
  deleteButton = new JButton("DELETE");
  deleteButton.setBounds(750,top+=gap,200,30); //X,Y,W,H
  deleteButton.setBackground(Color.RED);
  deleteButton.setForeground(Color.WHITE);
  deleteButton.setFont(font15);
  deleteButton.addActionListener(this);
  
  ///////////////// Show All Transport information ///////////////
  
  showAllButton = new JButton("SHOW ALL");
  showAllButton.setBounds(750,400,200,30); //X,Y,W,H
  showAllButton.setBackground(Color.BLUE);
  showAllButton.setForeground(Color.WHITE);
  showAllButton.setFont(font15);
  showAllButton.addActionListener(this);
  
  ///////////////// Clear Screen ///////////////
  
  clearButton = new JButton("CLEAR SCREEN");
  clearButton.setBounds(750,450,200,30); //X,Y,W,H
  clearButton.setBackground(Color.DARK_GRAY);
  clearButton.setForeground(Color.WHITE);
  clearButton.setFont(font15);
  clearButton.addActionListener(this);
  clearButton.addMouseListener(this);
  
  //Back Button
   backButton = new JButton("LOG OUT");
   backButton.setBounds(750,500,200,30);
   backButton.setFont(font15);
   backButton.setBackground(Color.RED);
   backButton.setForeground(Color.WHITE);
   backButton.addActionListener(this);
		
  
  //Data Display Area
  display = new JTextArea();
  display.setFont(font20);
  
  JScrollPane jsp = new JScrollPane(display);
  jsp.setBounds(250,95,475,490);
  this.add(jsp);

reloadData();
  
  
  //================= ADD ALL THE COMPONENTS TO CONTAINER ======================//
  this.add(title);
  this.add(subTitle);
  this.add(packageIdLabel);
  this.add(packageIdTextField);
  this.add(transportSystemLabel);
  this.add(transportSystemTextField);
  this.add(passengerNameLabel);
  this.add(passengerNameTextField);
  this.add(totalGuestCountLabel);
  this.add(totalGuestCountTextField);
  this.add(destinationLabel);
  this.add(destinationTextField);
  this.add(startDateLabel);
  this.add(startDateTextField);
  this.add(endDateLabel);
  this.add(endDateTextField);
  this.add(tourGuidedIncludedLabel);
  this.add(tourGuidedIncludedTextField);
  this.add(priceLabel);
  this.add(priceTextField);
  this.add(addButton);
  this.add(updateButton);
  this.add(searchLabel);
  this.add(searchTextField);
  this.add(searchButton);
  this.add(deleteLabel);
  this.add(deleteTextField);
  this.add(deleteButton);
  this.add(clearButton);
  this.add(showAllButton);
  this.add(backButton);
 //=================Image Example====================
  //image 
  JLabel transportImage = new JLabel(new ImageIcon("./images/Reg.png"));
  transportImage.setBounds(0,0, 1000,700);
  this.add(transportImage);


  this.setIconImage(new ImageIcon("./images/GL.png").getImage());
  //================= DISPLAY THE FRAME ======================//
  this.setVisible(true);
  
 }
 
 public void actionPerformed(ActionEvent e){
  if(addButton == e.getSource()){
   System.out.println("ADD CLICKED");
   
   if(transportList.getById(packageIdTextField.getText()) == null ){
    if( !passengerNameTextField.getText().isEmpty()&&
     !totalGuestCountTextField.getText().isEmpty()&&
     !destinationTextField.getText().isEmpty()&&
     !startDateTextField.getText().isEmpty()&&
     !endDateTextField.getText().isEmpty()&&
     !priceTextField.getText().isEmpty()
       ){
     Transport t = new Transport(packageIdTextField.getText(),
            typeComboBox.getSelectedItem().toString(),
         passengerNameTextField.getText(),
         Integer.parseInt(totalGuestCountTextField.getText()),
         destinationTextField.getText(),
         startDateTextField.getText(),
         endDateTextField.getText(),
         tgiCombobox.getSelectedItem().toString(),
         Double.parseDouble(priceTextField.getText()));
     
    
     transportList.insert(t);
     FileIO.writeTransportsInFile(t);
     reloadData();
    }
    else{
     JOptionPane.showMessageDialog(this,"Enter All Data first");
    }
   }
   else{
    JOptionPane.showMessageDialog(this,"Package Id Already used");
   }
   
   
   
  }
  
  else if(updateButton == e.getSource()){
   System.out.println("UPDATE CLICKED");
   
   if(transportList.getById(searchTextField.getText()) != null){
    if(!typeComboBox.getSelectedItem().toString().isEmpty()){
     transportList.getById(searchTextField.getText()).setTransportSystem(typeComboBox.getSelectedItem().toString());
    }
    if(!passengerNameTextField.getText().isEmpty()){
     transportList.getById(searchTextField.getText()).setPassengerName(passengerNameTextField.getText());
    }
    if(!totalGuestCountTextField.getText().isEmpty()){
     transportList.getById(searchTextField.getText()).setTotalGuestCount(Integer.parseInt(totalGuestCountTextField.getText()));
    }
    if(!destinationTextField.getText().isEmpty()){
     transportList.getById(searchTextField.getText()).setDestination(destinationTextField.getText());
    }
    if(!startDateTextField.getText().isEmpty()){
     transportList.getById(searchTextField.getText()).setStartDate(startDateTextField.getText());
    }
    if(!endDateTextField.getText().isEmpty()){
     transportList.getById(searchTextField.getText()).setEndDate(endDateTextField.getText());
    }
    if(!tgiCombobox.getSelectedItem().toString().isEmpty()){
     transportList.getById(searchTextField.getText()).setTourGuidedIncluded(tgiCombobox.getSelectedItem().toString());
    }
    if(!priceTextField.getText().isEmpty()){
     transportList.getById(searchTextField.getText()).setPrice(Double.parseDouble(priceTextField.getText()));
    }
    display.setText( transportList.getById(searchTextField.getText()).getAsString());
   }
   else{
    JOptionPane.showMessageDialog(this,"No Package Found with this ID");
   }
  }
  
  else if(searchButton == e.getSource()){
   System.out.println("SEARCH CLICKED");
   
   if(transportList.getById(searchTextField.getText()) != null){
    display.setText( transportList.getById(searchTextField.getText()).getAsString());
    
   }
   else{
    JOptionPane.showMessageDialog(this,"No Package Found with this ID");
   }
   
  }
  
  else if(deleteButton == e.getSource()){
   System.out.println("DELETE CLICKED");
   
   int option = JOptionPane.showConfirmDialog (this, "Are Sure to Delete?","Warning",JOptionPane.YES_NO_OPTION);
   if(option == JOptionPane.YES_OPTION){
    transportList.removeById(deleteTextField.getText());
    reloadData();
   }
  }
  
  else if(showAllButton == e.getSource()){
   System.out.println("SHOW ALL CLICKED");
   reloadData();
  }
  
  else if(clearButton == e.getSource()){
   System.out.println("CLEAR CLICKED");
   display.setText("");
  }
 else if(e.getSource() == backButton){
		System.out.println("BACK BUTTON CLICKED");
		
		int option = JOptionPane.showConfirmDialog (this, "Are Sure to log out?","Warning",JOptionPane.YES_NO_OPTION);
			 if(option == JOptionPane.YES_OPTION){
				LoginPage lp = new LoginPage();
				this.setVisible(false);
			 }
		}
		
		
   // mouse listener 
  
 }
 public void mouseExited(MouseEvent e) {
        if (e.getSource()==clearButton) {
            clearButton.setBackground(Color.DARK_GRAY);
            clearButton.setForeground(Color.WHITE);
        }
        if (e.getSource()== searchButton) {
            searchButton.setBackground(Color.YELLOW);
            searchButton.setForeground(Color.BLACK);
        }
    }
 
    public void mouseEntered(MouseEvent e) {
        if (e.getSource()== clearButton) {
            clearButton.setBackground(Color.WHITE);
            clearButton.setForeground(Color.RED);
        }
        if (e.getSource() == searchButton) {
            searchButton.setBackground(Color.WHITE);
            searchButton.setForeground(Color.GREEN);
        }
    }
 
    public void mousePressed(MouseEvent e) {
        if (e.getSource() ==clearButton) {
            clearButton.setBackground(Color.RED);
            clearButton.setForeground(Color.WHITE);
        }
        if (e.getSource() == searchButton) {
            searchButton.setBackground(Color.WHITE);
            searchButton.setForeground(Color.GREEN);
        }
    }
 
    public void mouseReleased(MouseEvent e) {}
    public void mouseClicked(MouseEvent e) {}

 
 
  
  
 
 
 
 public void reloadData(){
  display.setText(transportList.getAllAsString());
 }
 
}

          