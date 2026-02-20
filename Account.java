package srs;

import java.util.*;

public abstract class Account {

	private String username;
	private double monthlyPrice;
	private boolean active;
	private int monthsSubscribed;
	private List<String> activityLog;
	
	Account(String username, double monthlyPrice){
		this.username = username;
		this.monthlyPrice = monthlyPrice;
		this.active = false;
		this.monthsSubscribed = 0;
		this.activityLog = null;
	}

	String getUsername() {
		return username;
	}

	double getMonthlyPrice() {
		return monthlyPrice;
	}

	boolean isActive() {
		return active;
	}

	int getMonthsSubscribed() {
		return monthsSubscribed;
	}

	List<String> getactivityLog(){
		return activityLog;
	}
	
	void setMonthlyPrice(double price) {
		this.monthlyPrice = price;
	}
	void setMonthsSubscribed() {
		this.monthsSubscribed++;
	}
	void addActivityLog(String log) {
		activityLog.add(log);
	}
	void setUsername(String username) {
		this.username = username;
	}
	void activate() {
		if(active) {
			activityLog.add("Tried to activate already active account");
		}else {
			this.active = true;
		}
	}
	void deactivate() {
		if(monthsSubscribed < 3) {
			System.out.println("Cannot be deactivated because there are less than 3 months of subscription. ");
		}else if(active) {
			this.active = false;
		}else {
			System.out.println("This account has already been deactivated. ");
		}
	}
	boolean monthlyPoints() {
		return false;
	}
	
	abstract String type();
	abstract double calculateMonthlyCost();
	abstract boolean canAddDevice();
	
	public String toString() {
		String returnMessg =  "Type: " + type() + ", Username: " + getUsername() + ", Monthly price: " + getMonthlyPrice() 
				+ ", Actitity status: " + isActive() + ", months Subscribed: " + getMonthsSubscribed()
				+"\n Activity log: ";
		for(String log : getactivityLog()) {
			returnMessg += "\n " + log;
		}
		return returnMessg;
	}
	
}
