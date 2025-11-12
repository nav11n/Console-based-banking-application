package com.navin.bank.service;
import com.navin.bank.repository.UserRepository;
import com.navin.bank.entity.User;
import java.util.*;
public class UserService {
	private UserRepository userrepo=new UserRepository();
	
	public void printUsers() {
		userrepo.printUsers();
	}
	
	public User login(String username,String password) {
		return userrepo.login(username, password);
	}
	public boolean addCustomer(String username,String password,String contact) {
		return userrepo.addCustomer(username,password,contact);
	}
	public Double checkBalance(String userId) {
		return userrepo.checkBalance(userId);
	}
	public User getUser(String userId) {
		return userrepo.getUser(userId);
	}
	public boolean transferAmount(String userId,String payeeId,Double amount) {
		return userrepo.transferAmount(userId, payeeId, amount);
	}
	public void printTransaction(String userId) {
		userrepo.printTransaction(userId);
	}
	public void raiseChequebookRequest(String userId) {
		userrepo.raiseChequebookRequest(userId);
	}
	public Map<String,Boolean> getAllChequebookRequest() {
		return userrepo.getAllChequebookRequest();
	}
	public List<String> getuserIdForChequebookRequest() {
		return userrepo.getuserIdForChequebookRequest();
	}
	public void approveChequebookRequest(String userId) {
		 userrepo.approveChequebookRequest(userId);
	}
}
