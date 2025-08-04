package com.javafromom;

import java.sql.Connection;
import java.sql.SQLException;

public interface BankDao{
	
	
	
	
	
	

	    void withdraw(Connection conn,int amount,String userid) throws SQLException;
		void deposit(Connection conn,int amount,String userid )throws SQLException;
		public static final String balance = "1000";
		void viewbalance();
		public String getuserid();
		public void setuserid(String userid);
		public int getamount();
		public void setamount(int amount);
	
		public int getBalance();
		public void setBalance(int balance);
	}


