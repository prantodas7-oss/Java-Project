package EntityList;
import Entity.*;
 
public class AdminsList{
		private Admins admins[];
		public AdminsList(){
			admins = new Admins[1000];
		}
		public AdminsList(int size){
			admins = new Admins[size];
		}
		public void insertAdmins(Admins a){
		    boolean flag = false;
			for(int i=0; i<admins.length; i++){
			if(admins[i]== null){
				admins[i]= a;
				flag= true;
				break;
			}
		}
		if(flag){
			System.out.println("Successfully Inserted");
		}else{
			System.out.println("Insertation Failed");
		}
	}
}