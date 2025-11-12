package com.navin.bank.repository;
import com.navin.bank.entity.User;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
import com.navin.bank.entity.Transaction;
public class UserRepository {
	private static Set<User> users=new HashSet<>();
	private static List<Transaction> transactions=new ArrayList<>();
	private Map<String,Boolean> chequebookRequest=new HashMap<>(); 
	static {
		User user1=new User("admin","admin","123456789","admin",0.0);
		User user2=new User("user2","u2","1234589","user",2.0);
		User user3=new User("user3","u3","156789","user",3.0);
		User user4=new User("user4","u4 ","15698989","user",3.0);

		users.add(user3);
		users.add(user2);
		users.add(user1);
		users.add(user4);
	}
	
	public void printUsers() {
		System.out.println(users);
	}
	
	public User login(String username,String password) {
		List<User> finalList=users.stream()
				.filter(user -> user.getUsername().equals(username) && user.getPassword().equals(password))
				.collect(Collectors.toList());
		
		if(!finalList.isEmpty()) {
			return finalList.get(0);
		}
		else {
			return null;
		}
	}
	
	public boolean addCustomer(String username,String password,String contact) {
		User user=new User(username,password,contact,"user",500.0);
		return  users.add(user);
	}
	public Double checkBalance(String userId) {
		List<User> result=users.stream().filter(user -> user.getUsername().equals(userId)).collect(Collectors.toList());
		if(!result.isEmpty()) {
			return result.get(0).getBalance();
		}
		else
			return null;
	}
	
	public User getUser(String userId) {
		List<User> result=users.stream().filter(user -> user.getUsername().equals(userId)).collect(Collectors.toList());
		if(!result.isEmpty()) {
			return result.get(0);
		}
		return null;
	
	}
	
	public boolean transferAmount(String userId,String payeeId,Double amount) {
		boolean isDebit=debit(userId,amount,payeeId);
		boolean isCredit=credit(payeeId,amount,userId);
		
		return isDebit && isCredit;
	}
	
	private boolean debit(String userId,Double amount,String payeeUserId) {
		User user=getUser(userId);
		Double accBalance=user.getBalance();
		
		users.remove(user);
		Double finalBalance=accBalance-amount;
		user.setBalance(finalBalance);
		
		Transaction transaction=new Transaction(
				LocalDate.now(),payeeUserId,amount,"debit",accBalance,finalBalance,userId
				);
		//System.out.println(transaction);
		transactions.add(transaction);
		
		return users.add(user);
	}
	
	private boolean credit(String payeeUserId,Double amount,String userId) {
		User user=getUser(payeeUserId);
		Double accBalance=user.getBalance();
		users.remove(user);
		Double finalBalance=accBalance+amount;
		user.setBalance(finalBalance);
		
		Transaction transaction=new Transaction(
				LocalDate.now(),userId,amount,"credit",accBalance,finalBalance,payeeUserId
				);
		//System.out.println(transaction);
		transactions.add(transaction);
		return users.add(user);
	}
	
	public void printTransaction(String userId) {
		List<Transaction> filtered=transactions.stream().filter(transaction -> transaction.getTransactionPerformedBy().equals(userId)).collect(Collectors.toList());
		
		System.out.println("Date \t User Id \t Amount \t Type \t Initial Balance \t Final Balance ");
		System.out.println("----------------------------------------------------------------");
		for(Transaction t:filtered) {
			System.out.println(t.getTransactionDate()+"\t"+
						t.getTransactionUserId()+"\t"+
						t.getTransactionAmount()+"\t\t"+
						t.getTransactionType()+"\t\t"+
						t.getInitialBalance()+"\t\t"+
						t.getFinalBalance()	
					);
		}
		System.out.println("----------------------------------------------------------------");
	
	}
	
	public void raiseChequebookRequest(String userId) {
		chequebookRequest.put(userId, false);
	}
	
	public Map<String,Boolean> getAllChequebookRequest() {
		return chequebookRequest;
	}
	
	public List<String> getuserIdForChequebookRequest() {
		List<String> userIds=new ArrayList<>();
		
		for(Map.Entry<String,Boolean> entry: chequebookRequest.entrySet()) {
			if(!entry.getValue()) {
				userIds.add(entry.getKey());
			}
		}
		return userIds;
	}
	
	public void approveChequebookRequest(String userId) {
		if(chequebookRequest.containsKey(userId)) {
			chequebookRequest.put(userId,true);
		}
	}
	
}
