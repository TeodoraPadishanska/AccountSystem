package srs;

import java.util.*;

public class FamilyAccount extends PremiumAccount{

	Map<String, Integer> familyProfiles = new HashMap<>();
	
	FamilyAccount(String u, double m, int currentDevices, boolean ultraHD) {
		super(u, m, currentDevices, ultraHD);
	}
	
	void addProfile(String name, int age){
		familyProfiles.put(name, age);
		
		if(familyProfiles.size() > 4) {
			setMonthlyPrice(getMonthlyPrice() + getMonthlyPrice()*20/100);
		}
		
	}
	
	@Override
	boolean canAddDevice() {
		if(getCurrentDevices() <= familyProfiles.size() + 2) {
			return true;
		}else {
			return false;
		}
	}
	
	@Override
	String type() {
		return "FAMILY";
	}
	
	public String toString() {
		String returnMessg =  "Type: " + type() + ", Username: " + getUsername() + ", Monthly price: " + getMonthlyPrice() 
				+ ", Actitity status: " + isActive() + ", months Subscribed: " + getMonthsSubscribed() + ", Devices: " 
				+ getCurrentDevices() + ", Ultra HD: " + isUltraHD() + ", Loyalty points: " + getLoyaltyPoints()
				+ ", Members: " + familyProfiles.size()
				+"\n Activity log: ";
		for(String log : getactivityLog()) {
			returnMessg += "\n " + log;
		}
		return returnMessg;
	}
}
