package Entity;

public class Admins{
	private String userName;
	private String userPass;
	private String phoneNo;
	private String city;
	public Admins(){}
	public Admins(String userName, String userPass, String phoneNo, String city){
		setUserName(userName);
		setUserPass(userPass);
		setPhoneNo(phoneNo);
		setCity(city);
	}
	public void setUserName(String userName){
		this.userName = userName;
	}
	public void setUserPass(String userPass){
		this.userPass = userPass;
	}
	public void setPhoneNo(String phoneNo){
		this.phoneNo = phoneNo;
	}
	public void setCity(String city){
		this.city = city;
	}
	public String getUserName(){return userName;}
	public String getUserPass(){return userPass;}
	public String getPhoneNo(){return phoneNo;}
	public String getCity(){return city;}
}