package com.javafromom;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public abstract class ClientTest implements BankDao 

{

	public static void main(String[] args) throws ClassNotFoundException {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the bankaccount number ");
		int srcno = sc.nextInt();
		System.out.println("enter the destiny  bankaccount number ");
		int destno = sc.nextInt();
		System.out.println("enter the amount ");
		int amt = sc.nextInt();
		  try {
	        	Class.forName("org.sqlite.JDBC");
	            Connection conn = DriverManager.getConnection("jdbc:sqlite:C:/User/hahaha.db");
	            
	            Statement st = conn.createStatement();
	           
	            
	            
	            ClientTest objc = new ClientTest(conn);


	            try {

	            }catch(Exception e) {
            	
	            }
	            
	            System.out.println("1: Press to withdraw  ");
    		System.out.println("2: Press to deposit ");
	    		System.out.println("3: Press to balance  ");
	    		System.out.println("4: Press to exit ");
	    		
    		System.out.println("----------------------------------------------------------------------------");
	    		System.out.println("enter the option");
	    		int option = sc.nextInt();
	    		switch(option)
	    		{
    		case 1:{
    			System.out.println("enter the amount ");
    			int amount = sc.nextInt();
    			System.out.println("enter the userid ");
    			String userid = sc.next();
    			withdraw(conn,amount,userid)
    			
    		}
    			
	    			
	    		}
	    		case 2:{
    			
    			System.out.println("enter the amount ");
    			int amount = sc.nextInt();
    			System.out.println("enter the userid ");
    			String userid = sc.next();
    			deposit(conn,amount,userid);
	    			
	    			
	    		}
   		case 3:{
	    			break;	    		}
	    			
	    		}
	    			
	    			
			         
	         
	         conn.close();
	         


	        } catch (SQLException e) {
	            System.out.println("Something went wrong: " + e.getMessage());
	        }
		  
		  
		  

	        }

	@Override
	public void withdraw(Connection conn, int amount,String userid) throws SQLException {
		String withdraw = "update bankmanagement set balance=balance-? where accid = ?";
    	PreparedStatement pstmt = conn.prepareStatement(withdraw);
    	pstmt.setInt(1, amount);
    	pstmt.setString(2, userid);
    	
    	
    	
		
		
	}

	@Override
	public void deposit(Connection conn, int amount,String userid) throws SQLException {
		// TODO Auto-generated method stub
		String deposit = "update bankmanagement set balance=balance+? where accid = ?";
    	PreparedStatement pstmt = conn.prepareStatement(deposit);
    	pstmt.setInt(1, amount);
    	pstmt.setString(2, userid);
    	
    	
    	
    	
		
	}
	        
	}




