package EntityList;
import Entity.*;
 
public class TransportList{
	private Transport transports[];
	public TransportList(){
		 transports = new Transport[9];
	}
	public TransportList(int size){
		transports = new Transport[size];
	}
	public void insert(Transport t){
		boolean flag = false;
		for(int i=0; i<transports.length; i++){
			if(transports[i]== null){
				transports[i]= t;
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
	public Transport getById(String id){
		boolean flag = false;
		Transport t = null;
		for(int i=0; i<transports.length; i++){
			if(transports[i]!=null){
				if(transports[i].getPackageId().equals(id)){
					flag = true;
					t = transports[i];
					break;
				}
			}
		}
		if (flag){
			System.out.println("Tour Package Found");
		}else{
			System.out.println("Tour Package is not Found");
		}
		return t;
	}
	public void removeById(String id){
		boolean flag = false;
		for(int i=0; i<transports.length; i++){
			if(transports[i]!=null){
				if(transports[i].getPackageId().equals(id)){
					flag = true;
					transports[i] = null;
					break;
				}
			}
		}
		if(flag){
			System.out.println("Package Removed Successfully");
		}else{
			System.out.println("Package is not Found");
		}
	}
	public void showAll(){
		for(int i=0; i<transports.length; i++){
			if(transports[i]!= null){
				System.out.println("*********");
				transports[i].showInfo();
				System.out.println("*********");
			}
		}
	}
	public String getAllAsString(){
		String s = "";
		for(int i=0;i<transports.length;i++){
			if(transports[i]!=null){
				s+="............SL no: "+(i+1)+".............\n"+"\n";
				s+= transports[i].getAsString();
				s+="\n";
			}
		}
		return s;
	}
}