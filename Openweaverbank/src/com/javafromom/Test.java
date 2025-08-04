package com.javafromom;


import java.sql.*;
import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;
import java.util.UUID;

public class Test {

    public static void main(String[] args) throws ClassNotFoundException {
    	
    	Scanner sc = new Scanner(System.in);
    	System.out.println("enter the frist name ");
    	String fristname = sc.next();
    	System.out.println("enter the last name ");
    	String lastname = sc.next();
//    	System.out.println("Please enter your birth date  ");
//    	String dateofbirth = sc.nextLine();
    	System.out.println("plz enter the birthdate");
    	String dateofbirth = sc.next();
    	System.out.println("enter the emailaddress ");
    	String emailaddress = sc.next();
    	System.out.println("enter the sex ");
    	String sex = sc.next();
    	
      	LocalDate Dob;
        Dob = LocalDate.parse(dateofbirth);    
        LocalDate currentDate = LocalDate.now();
        int age = Period.between(Dob,currentDate).getYears();
    	

//    	String[] userid
//    	="abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".toCharArray();
//    	
//
//    	StringBuilder random = new StringBuilder();
//
//    	for(int i =0; i < 9; i++) {
//    	int index = (int) (Math.random().ALPHA);
//    	random.append(userid[index]);
//    	 UUID userid =UUID.randomUUID();
//    	
//    	
//    	
//    	   
        UUID userid =UUID.randomUUID();
    	
		User obj = new User(fristname, lastname ,dateofbirth ,emailaddress ,sex  ,age, "sdfghjk");
    	
    	

        try {
        	Class.forName("org.sqlite.JDBC");
            Connection conn = DriverManager.getConnection("jdbc:sqlite:C:/User/hahaha.db");


            try {

            }catch(Exception e) {
            	
            }
        
            
            System.out.println("1: Press to insert ");
    		System.out.println("2: Press to Delete ");
    		System.out.println("3: Press to display ");
    		System.out.println("4: Press to exit ");
    		
    		System.out.println("----------------------------------------------------------------------------");
    		System.out.println("enter the option");
    		int option = sc.nextInt();
    		switch(option)
    		{
    		case 1:{
    			insertData(conn,obj);
    			
    		}
    		case 2:{
    			System.out.println("enter the user id to delete");
    			String datatoDelete = sc.next() ;
    			deleteTable(conn,datatoDelete);
    			
    		}
    		case 3:{
    			
    		}
    			
    		}
    			
    			
		         
         
         conn.close();
         


        } catch (SQLException e) {
            System.out.println("Something went wrong: " + e.getMessage());
        }

        }
        
        private static void display(Connection conn ,User obj)throws SQLException{
        	String selectSQL = " SELECT * from userdetails";
        	Statement stmt = conn.createStatement(); 
        	ResultSet rs = stmt.executeQuery(selectSQL);
        	
        	System.out.println("---------------userdetails----------");
        	while(rs.next()) {
        		 System.out.println(rs.getString("fristname") + " " +
                         rs.getInt("lastname") + " " +
                         rs.getString("dateofbirth")+ " " +
                         rs.getString("emailid")+ " " +
                         rs.getString("sex")+ " " + 
                         rs.getString("age")+ " " + 
                         rs.getString("userid"));
        		 
        	
        		 
        		 
        		 
        		
        			
                      }
        	System.out.println("---------------------------------------");
        		
        		}
        
        private static void insertData(Connection conn,User obj) throws SQLException {
        	String insertSQL = "Insert INTO useridentity (fristname, lastname ,dateofbirth,emailid ,sex ,age ,userid) VALUES (?,?,?,?,?,?,?)";
        	PreparedStatement pstmt = conn.prepareStatement(insertSQL);
        	pstmt.setString(1, obj.getFristname());
        	pstmt.setString(2, obj.getLastname());
        	pstmt.setString(3, obj.getDateofbirth());
        	pstmt.setString(4, obj.getEmailid());
        	
        	pstmt.setString(5, obj.getSex());
        	pstmt.setInt(6, obj.getAge());
        	pstmt.setString(7, obj.getUserid());
        	
        	int i = pstmt.executeUpdate();
        	System.out.println(i);
        	
    }
        private static void createTable(Connection conn) throws SQLException{
        	
        	String createsql = "" +
        	"CREATE TABLE indexreg " +
        	" ( "	+
        	"fristname varchar(255), " +
        	"accno integer,"+
        	" emailaddress varchar(255),"+
        	" dateofbirth varchar(255),"+
        	" sex varchar(10),"+ ")" +
        	"";
        	Statement stmt = conn.createStatement();
        	stmt.execute(createsql);
      
        }
        private static boolean deleteTable(Connection conn,String userid) throws SQLException{ 
        	String insertSQL = "delete from useridentity where userid=?";
        	PreparedStatement pstmt = conn.prepareStatement(insertSQL);
        	pstmt.setString(1, userid);
        	
        	        	
           pstmt.executeUpdate();
        	return true;
        	
        	
        	
        }
 }