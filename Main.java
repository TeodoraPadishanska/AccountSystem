package srs;

import java.util.*;

public class Main {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
//		int currentDevices = 0;
//		BasicAccount basicAccount = new BasicAccount("Basic", 50, currentDevices);
//		PremiumAccount premiumAccount = new PremiumAccount("Premium", 70, 1, true);
//		PremiumAccount SecPremiumAccount = new PremiumAccount("Premium2", 80, 2, false);
//		FamilyAccount familyAccount = new FamilyAccount("Family", 130, 3, true);
		
		StreamingPlatform sPlatform = new StreamingPlatform();
		
		System.out.println("Options: ");
		System.out.println("1) Add account ");
		System.out.println("2) Deactivate/activate account ");
		System.out.println("3) Add devices ");
		System.out.println("Options: ");
		System.out.println("Options: ");

		
		while(true) {
			int option = scan.nextInt();
			scan.nextLine();
			
			if(option == 1) {
				
				String type = scan.nextLine();
				
				if(type.equals("basic")) {

					System.out.print("Username: ");
					String username = scan.nextLine();
					System.out.print("Monthly price: ");
					double monthlyPrice = 80;
					int currentDevices = 1;
					
					BasicAccount basicAccount = new BasicAccount(username, monthlyPrice, currentDevices);
					basicAccount.setMonthsSubscribed();
					basicAccount.activate();
					
					
					sPlatform.addAccount(basicAccount);
				
				}else if(type.equals("premium")) {

					System.out.print("Username: ");
					String username = scan.nextLine();
					System.out.print("HD (true/false): ");
					boolean hd = scan.nextBoolean();
					System.out.print("Monthly price: ");
					double monthlyPrice = 90;
					int currentDevices = 1;
					
					PremiumAccount premiumAccount = new PremiumAccount(username, monthlyPrice, currentDevices, hd);
									
					premiumAccount.setMonthsSubscribed();
					premiumAccount.activate();
					
					sPlatform.addAccount(premiumAccount);
				
				}else if(type.equals("family")) {
					
					System.out.print("Username: ");
					String username = scan.nextLine();
					System.out.print("HD (true/false): ");
					boolean hd = scan.nextBoolean();
					System.out.print("Monthly price: ");
					double monthlyPrice = 180;
					System.out.print("Members: ");
					int members = scan.nextInt();
					scan.nextLine();
					int currentDevices = members;
					
					FamilyAccount familyAccount = new FamilyAccount(username, monthlyPrice, currentDevices, hd);
					
					for(int i = 0; i<members; i++) {
						System.out.print("Username: ");
						String name = scan.nextLine();
						System.out.print("Age: ");
						int age = scan.nextInt();
						scan.nextLine();
						
						familyAccount.addProfile(name, age);
					}
					
					sPlatform.addAccount(familyAccount);
					
				}else {
					System.out.println("Invalid option");
				}
				
				sPlatform.printAllAccounts();
				for(Account acc : sPlatform.accounts) {
					acc.setMonthsSubscribed();
				}
				
				
			}else if(option == 2) {
				System.out.println("Deactivate or Activate");
				String x = scan.nextLine();
				
				System.out.print("Username: ");
				String username = scan.nextLine();
				for(Account acc : sPlatform.accounts) {
					if(acc.getUsername().equals(username)) {
						if(x.equals("Activate")) {
							acc.activate();
						}else if(x.equals("Deactivate")) {
							acc.deactivate();
						}
						break;
					}
				}
				
				
			}else if(option == 3) {
				System.out.print("Username: ");
				String username = scan.nextLine();
				System.out.print("Devices you want to add (number): ");
				int devices = scan.nextInt();
				scan.nextLine();
				
				for(Account acc : sPlatform.accounts) {
					if(acc.getUsername().equals(username)) {
						
					}
				}
				
			}
			
//			for(Account acc : sPlatform.accounts) {
//				if(acc.isActive()) {
//					acc.setMonthsSubscribed();
//					
//				}
//				
//			}
//			
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		boolean active = true;
//		premiumAccount.setActive(active);
//
//		currentDevices = scan.nextInt();
//		//basicAccount.setActive(false);
////		for(int i = 0; i<4; i++) {
////			premiumAccount.addDevice();
////		}
//		
//		sPlatform.addAccount(basicAccount);
//		sPlatform.addAccount(premiumAccount); 
//		sPlatform.addAccount(SecPremiumAccount);
//		sPlatform.addAccount(familyAccount);
//		
//		sPlatform.printAllAccounts();
//		System.out.println();
//		
//		for(Account x : sPlatform.accounts) {
//			x.setMonthsSubscribed(6);
//		}
//		
//		sPlatform.activateAll();
//		System.out.println(sPlatform.findMostExpensiveAccount());
//		sPlatform.printAllAccounts();
//		System.out.println();
//
//		
//		familyAccount.setMonthsSubscribed(12);
//		sPlatform.printAllAccounts();
//		System.out.println();
//
//		familyAccount.setUltraHD(true);
//		sPlatform.printAllAccounts();
//		System.out.println();
//
//		familyAccount.addProfile("Mum", 40);
//		familyAccount.addProfile("Dad", 41);
//		familyAccount.addProfile("d1", 12);
//		familyAccount.addProfile("d2", 18);
//		familyAccount.addProfile("s", 15);
//		sPlatform.printAllAccounts();

	}

}
