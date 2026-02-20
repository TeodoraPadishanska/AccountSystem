package srs;

public class BasicAccount extends Account{

	private int maxDevices;
	private int currentDevices;
	
	BasicAccount(String username, double  monthlyPrice, int currentDevices) {
		super(username, monthlyPrice);
		this.maxDevices = 3;
		this.currentDevices = currentDevices;
	}
	
	int getCurrentDevices() {
		return currentDevices;
	}
	int getMaxDevices() {
		return maxDevices;
	}

	
	@Override
	double calculateMonthlyCost() {
		return getMonthlyPrice() + (currentDevices * 1.50);
	}

	@Override
	boolean canAddDevice() {
		if(currentDevices <= maxDevices) {
			return true;
		}else {
			return false;
		}
	}

	boolean monthlyPoints() {
		return false;
	}
	
	void addDevice(int number) {
		if(canAddDevice() && isActive()) {
			currentDevices++;
			addActivityLog("Added new device.");
		}
		else if(canAddDevice() && !isActive()) {
			activate();
			currentDevices++;
			addActivityLog("Added new device.");
		}else {
			System.out.println("Cannot add new devices.");
			addActivityLog("Tried to add new device.");
		}
	}
	
	@Override
	String type() {
		return "BASIC";
	}
	
	public String toString() {
		String returnMessg =  "Type: " + type() + ", Username: " + getUsername() + ", Monthly price: " + getMonthlyPrice() 
				+ ", Actitity status: " + isActive() + ", months Subscribed: " + getMonthsSubscribed() + ", Devices: " 
				+ getCurrentDevices()
				+"\n Activity log: ";
		for(String log : getactivityLog()) {
			returnMessg += "\n " + log;
		}
		return returnMessg;
	}

	
}
