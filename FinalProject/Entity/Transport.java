package Entity;

public class Transport{
	private String packageId;
	private String transportSystem;
	private String passengerName;
	private int totalGuestCount;
	private String destination;
	private String startDate;
	private String endDate;
	private String tourGuidedIncluded;
	private double price;
	public Transport(){}
	public Transport(String packageId,String transportSystem,String passengerName,int totalGuestCount,String destination,
					String startDate,String endDate,String tourGuidedIncluded,double price){
						setPackageId(packageId);
						setTransportSystem(transportSystem);
						setPassengerName(passengerName);
						setTotalGuestCount(totalGuestCount);
						setDestination(destination);
						setStartDate(startDate);
						setEndDate(endDate);
						setTourGuidedIncluded(tourGuidedIncluded);
						setPrice(price);
					}
	public void setPackageId(String packageId){
		this.packageId = packageId;
	}
	public void setTransportSystem(String transportSystem){
		this.transportSystem = transportSystem;
	}
	public void setPassengerName(String passengerName){
		this.passengerName = passengerName;
	}
	public void setTotalGuestCount(int totalGuestCount){
		this.totalGuestCount = totalGuestCount;
	}
	public void setDestination(String destination){
		this.destination = destination;
	}
	public void setStartDate(String startDate){
		this.startDate = startDate;
	}
	public void setEndDate(String endDate){
		this.endDate = endDate;
	}
	public void setTourGuidedIncluded(String tourGuidedIncluded){
		this.tourGuidedIncluded = tourGuidedIncluded;
	}
	public void setPrice(double price){
		this.price = price;
	}

	public String getPackageId(){return packageId;}
    public String getTransportSystem(){return transportSystem;}
    public String getPassengerName(){return passengerName;}
    public int getTotalGuestCount(){return totalGuestCount;}
    public String getDestination(){return destination;}
    public String getStartDate(){return startDate;}
    public String getEndDate(){return endDate;}
    public String getTourGuidedIncluded(){return tourGuidedIncluded;}
    public double getPrice(){return price;}

	public void showInfo(){
		System.out.println();
		System.out.println();
		System.out.println("Package ID: "+ packageId);
		System.out.println();
		System.out.println("Transport System: "+ transportSystem);
		System.out.println();
		System.out.println("Passenger Name: "+ passengerName);
		System.out.println();
		System.out.println("Total Guest Count: "+ totalGuestCount+" members");
		System.out.println();
		System.out.println("Destination: "+destination);
		System.out.println();
		System.out.println("Starting Date: "+ startDate);
		System.out.println();
		System.out.println("Ending Date: "+ endDate);
		System.out.println();
		System.out.println("Tour Guide Included: "+ tourGuidedIncluded);
		System.out.println();
		System.out.println("Total Cost: "+price+" TK");
		System.out.println();
		System.out.println();
	}
	public String getAsString(){
		String t= "Package ID: "+ packageId+"\n"+
		"Transport System: "+ transportSystem+"\n"+
		"Passenger Name: "+ passengerName+"\n"+
		"Total Guest Count: "+ totalGuestCount+" members"+"\n"+
		"Destination: "+destination+"\n"+
		"Starting Date: "+ startDate+"\n"+
		"Ending Date: "+ endDate+"\n"+
		"Tour Guide Included: "+ tourGuidedIncluded+"\n"+
		"Total Cost: "+price+" TK"+"\n";
		return t;
	}
}