package com.navin.bank.main;
import com.navin.bank.service.UserService;
import com.navin.bank.entity.User;
import java.util.*;
public class Main {
	private static Scanner sc=new Scanner(System.in);
	
	static	Main main=new Main();
	static UserService userService=new UserService();
	public static void main(String args[]) {
		 
		 
	while(true) {	
	System.out.println("Enter the username");
	String username=sc.next();
	
	System.out.println("Enter the password");
	String pass=sc.next();
	
	//userService.printUsers();
	
	User user=userService.login(username, pass);
	if(user!=null && user.getRole().equals("admin")) {
		System.out.println("admin is here");
		main.initAdmin();
	}
	else if(user!=null && user.getRole().equals("user"))
	{
		System.out.println("cussy is here");
		main.initCustomer(user);
	}
	else {
		System.out.println("Login failed");
	}
	
	}
	
	}
	
	private void initAdmin() {
		boolean flag=true;
		
		while(flag) {
		System.out.println("1.Exit/Logout");
		System.out.println("2.Create a customer");
		System.out.println("3.See all transactions");
		System.out.println("4.Check Balance");
		System.out.println("5.Approve Chequebook request");
		int selected=sc.nextInt();
		
		switch(selected) {
		case 1:
			flag=false;
			System.out.println("Successfully logged out");
			break;
		case 2:
			main.addCustomer();
			break;
		case 3:
			System.out.println("Enter the userId");
			String username=sc.next();
			main.printTransaction(username);
			break;
		case 4:
			System.out.println("Enter the userId");
			String userName=sc.next();
			Double balance=main.checkBalance(userName);
			System.out.println("Balance is: "+balance);
			break;
		case 5:
			List<String> userIds=main.getuserIdForChequebookRequest();
			System.out.println("Please select userIds from below..");
			System.out.println(userIds);

			String userId=sc.next();
			main.approveChequebookRequest(userId);
			System.out.println("Chequebook is approved");
			break;
			
		default:
			System.out.println("Wrong choice");
		}
		
		}
		
	}
	private void addCustomer() {
		System.out.println("Enter username");
		String username=sc.next();
		System.out.println("Enter password");
		String password=sc.next();
		System.out.println("Enter contact");
		String contact=sc.next();
		
		boolean result=userService.addCustomer(username, password, contact);
		if(result) {
			System.out.println("Customer account created successfully");
		}
		else {
			System.out.println("Customer account creation failed");
		}
		
	}
	
	private void initCustomer(User user) {
		boolean flag=true;
		
		while(flag) {
			System.out.println("1.Exit/Logout");
			System.out.println("2.Check balance");
			System.out.println("3.Fund transfer");
			System.out.println("4.Transaction history");
			System.out.println("5.Raise chequebook request");
			int selected=sc.nextInt();
			switch(selected) {
			case 1:
				flag=false;
				System.out.println("You are successfully logged out");
				break;
			case 2:
				Double balance=main.checkBalance(user.getUsername());
				if(balance!=null) {
					System.out.println("Balance is "+balance);
				}
				else {
					System.out.println("Check your username ");
				}
				break;
			case 3:
				main.fundTransfer(user);
			break;
			case 4:
				main.printTransaction(user.getUsername());
			break;
			case 5:
				String userId=user.getUsername();
				Map<String,Boolean> map=main.getAllChequebookRequest();
				if(map.containsKey(userId) && map.get(userId)) {
					System.out.println("You have already raised a request and is approved");
				}
				else if(map.containsKey(userId) && !map.get(userId)){
					System.out.println("You have already raised a request and is being processed");

				}
				else {
					System.out.println("Chequebook is raised successfully");
					main.raiseChequebookRequest(user.getUsername());
				}
			break;
			   default:
				   System.out.println("Enter valid option");
				
			}
		}
	}
	
	private void printTransaction(String userId) {
		userService.printTransaction(userId);
	}
	
	private void fundTransfer(User userDetail) {
		System.out.println("Enter account id for transfer of money");
		String payeeId=sc.next();
		User id=getUser(payeeId);
		if(id==null) {
			System.out.println("Enter valid user id");
		}
		else{
			System.out.println("Enter amount to transfer");
			Double amount=sc.nextDouble();
			Double userBalance=checkBalance(userDetail.getUsername());
			if(userBalance>=amount) {
				boolean result=userService.transferAmount(userDetail.getUsername(), payeeId, amount);
				if(result) {
						System.out.println("Amount transferred successfully");
				}
				else {
					System.out.println("Amount transfer failed");
				}
			}
			else {
				System.out.println("Your balance is insufficient "+userBalance);
			}
			
		}
	}
	
	private void raiseChequebookRequest(String userId) {
		userService.raiseChequebookRequest(userId);
	}
	
	private Map<String,Boolean> getAllChequebookRequest() {
		return userService.getAllChequebookRequest();
	}
	
	private List<String> getuserIdForChequebookRequest() {
		return userService.getuserIdForChequebookRequest();
	}
	
	private User getUser(String userId) {
		return userService.getUser(userId);
	}
	
	private void approveChequebookRequest(String userId) {
		 userService.approveChequebookRequest(userId);
	}
	
	private Double checkBalance(String userId) {
		return userService.checkBalance(userId);
		
	}
	
	
}
