package com.javafromom;

public class User {
	
    public  String fristname ;
	public String lastname;
	public  String dateofbirth;
	public String emailid;
	public String sex;
	public int age;
	public String userid;
	
	
	
	public User(String fristname, String lastname, String dateofbirth, String emailid, String sex, int age,
			String userid) {
		
		this.fristname = fristname;
		this.lastname = lastname;
		this.dateofbirth = dateofbirth;
		this.emailid = emailid;
		this.sex = sex;
		this.age = age;
		this.userid = userid;
	}
	
	
	
	public User(String userid) {
		super();
		this.userid = userid;
	}
	



	public User() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	


//	@Override
//	public String toString() {
//		return "User [fristname=" + fristname + ", lastname=" + lastname + ", dateofbirth=" + dateofbirth + ", emailid="
//				+ emailid + ", sex=" + sex + ", age=" + age + ", userid=" + userid + ", transaction=" + transaction
//				+ ", balance=" + balance + "]";
//	}


	public String getFristname() {
		return fristname;
	}
	public void setFristname(String fristname) {
		this.fristname = fristname;
	}
	public String getLastname() {
		return lastname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
	}
	public String getDateofbirth() {
		return dateofbirth;
	}
	public void setDateofbirth(String dateofbirth) {
		this.dateofbirth = dateofbirth;
	}
	public String getEmailid() {
		return emailid;
	}
	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}
	public String getSex() {
		return sex;
	}
	public void setSex(String sex) {
		this.sex = sex;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getUserid() {
		return userid;
	}
	public void setUserid(String userid) {
		this.userid = userid;
	}
	
	
	
	

}
