package srs;

import java.util.*;

public class StreamingPlatform {

	List<Account> accounts = new ArrayList<>();
	
	void addAccount(Account acc){
		accounts.add(acc);
	}
	
	void activateAll() {
		for(Account acc : accounts) {
			if(!acc.isActive()) {
				acc.activate();
			}
		}
	}
	
	void printAllAccounts() {
		for(Account a : accounts) {
			System.out.println("Username: " + a.getUsername() + 
					", Monthly price: " + a.getMonthlyPrice() + 
					", Active: " + a.isActive() +
					", Subscribed Months: " + a.getMonthsSubscribed()+
					", Activity: " + a.getactivityLog());
		}
	}
	
	String findMostExpensiveAccount(){
		Account mostExsp = accounts.get(0);
		for(int i = 1; i<accounts.size(); i++) {
			if(mostExsp.getMonthlyPrice() < accounts.get(i).getMonthlyPrice()) {
				mostExsp = accounts.get(i);
			}
		}
		return "Username: " + mostExsp.getUsername() + 
				", Monthly price: " + mostExsp.getMonthlyPrice() + 
				", Activity status: " + mostExsp.isActive() +
				", Subscribed Months: " + mostExsp.getMonthsSubscribed();
	}
	
	void simulateMonth() {
		for(Account acc : accounts) {
			if(acc.type().equals("PREMIUM")){
				
			}
		}
	}
	
	
	
}
