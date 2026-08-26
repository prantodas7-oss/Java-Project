package Files;
import java.io.*;
import java.util.Scanner;
import Entity.*;
import EntityList.*;


public class FileIO{
 public static boolean checkUser(String userName, String userPass){
  boolean flag = false;
  try{
   Scanner fsc = new Scanner(new File("./Files/admins.txt"));
   while(fsc.hasNextLine()){
    String line = fsc.nextLine();
    String data[] =line.split(";");
    if(userName.equals(data[0]) && userPass.equals(data[1])){
     flag = true;
     break;
    }
   }
   fsc.close();
  }
  catch(Exception ex){
   System.out.println("Missing Users File!");
  } 
  return flag;
 }
 
 public static void loadTransportsFromFile(TransportList transportList){
  try{
   Scanner fsc = new Scanner(new File("./Files/transports.txt"));
   while(fsc.hasNextLine()){
    String line = fsc.nextLine();
    String data[] = line.split(";");
    
    Transport t = new Transport(data[0],data[1],data[2],
          Integer.parseInt(data[3]),
          data[4], data[5],data[6],data[7],
          Double.parseDouble(data[8]));
    
    transportList.insert(t);
   }
   fsc.close();
  }
  catch(Exception ex){
   System.out.println("Missing Transports File");
  } 
 }
 
 public static void writeTransportsInFile(Transport t){
  try{
   FileWriter fw = new FileWriter(new File("./Files/transports.txt"),true);
   String line = t.getPackageId()+";"+t.getTransportSystem()+";"+
      t.getPassengerName()+";"+t.getTotalGuestCount()+";"+
      t.getDestination()+";"+t.getStartDate()+";"+t.getEndDate()+";"+
      t.getTourGuidedIncluded()+";"+t.getPrice()+"\n";
      
   fw.write(line);
   fw.flush();
   fw.close();
  }
  catch(Exception ex){
   System.out.println("Missing Transports File");
  }
 } 
 
 public static void writeAdminsInFile(Admins a){
  try{
   FileWriter fw = new FileWriter(new File("./Files/admins.txt"),true);
   String line = a.getUserName()+";"+
      a.getUserPass()+";"+a.getPhoneNo()+";"+
      a.getCity()+"\n";
      
   fw.write(line);
   fw.flush();
   fw.close();
  }
  catch(Exception ex){
   System.out.println("Please , Register.");
  }
 }
 
}