	package com.oibsip.atm;
	
	import java.util.ArrayList;
	
	public class Account {
	
	    private String userId;
	    private int pin;
	    private double balance;
	    private ArrayList<Transaction> transactions;
	
	    public Account(String userId, int pin, double balance ) {
	        this.userId = userId;
	        this.pin = pin;
	        this.balance = balance;
	        this.transactions = new ArrayList<>();
	    }
	    public String getUserId() {
	        return userId;
	    }
	
	    public int getPin() {
	        return pin;
	    }
	
	    public double getBalance() {
	        return balance;
	    }
	
	    public void setBalance(double balance) {
	        this.balance = balance;
	    }
	
	    public void addTransaction(Transaction transaction) {
	        transactions.add(transaction);
	    }
	
	    public ArrayList<Transaction> getTransactions() {
	        return transactions;
	    }
	}