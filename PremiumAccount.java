package srs;

public class PremiumAccount extends BasicAccount{
	
	private boolean ultraHD;
	private int loyaltyPoints = 0;
	
	PremiumAccount(String u, double m, int currentDevices, boolean ultraHD) {
		super(u, m,currentDevices);
		this.ultraHD = ultraHD;		
	}

	boolean isUltraHD() {
		return ultraHD;
	}
	void setUltraHD(boolean ultraHD) {
		this.ultraHD = ultraHD;
	}
	
	int getLoyaltyPoints() {
		return loyaltyPoints;
	}
	
	
	boolean monthlyPoints() {
		if(loyaltyPoints % 100 == 0) {
			System.out.println("One free month");
			return true;
		}else {
			if(isActive()) {
				loyaltyPoints+=10;
				return false;
			}
			return false;
		}
		
	}
	
	@Override
	String type() {
		return "PREMIUM";
	}
	
	@Override
	double calculateMonthlyCost(){
		if(monthlyPoints()) {
			addActivityLog("Free Month");
			return 0;
		}else if(isUltraHD()) {
			return getMonthlyPrice() + 5.99;
		}else {
			return getMonthlyPrice();
		}
			
	}
	
	public String toString() {
		String returnMessg =  "Type: " + type() + ", Username: " + getUsername() + ", Monthly price: " + getMonthlyPrice() 
				+ ", Actitity status: " + isActive() + ", months Subscribed: " + getMonthsSubscribed() + ", Devices: " 
				+ getCurrentDevices() + ", Ultra HD: " + isUltraHD() + ", Loyalty points: " + getLoyaltyPoints()
				+"\n Activity log: ";
		for(String log : getactivityLog()) {
			returnMessg += "\n " + log;
		}
		return returnMessg;
	}
	
}
