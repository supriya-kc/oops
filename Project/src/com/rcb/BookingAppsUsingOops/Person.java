package com.rcb.BookingAppsUsingOops;

public class Person {
	private String userName;
	private String password;
	private long mobileNo;
	private int otp;
	private String email;
	
	BookingApp b;
	
	Person(){}
	
	Person(String userName,String password)
	{
	  this.userName = userName;
	  this.password = password;
	}
	Person(long mobileNo,int otp)
	{
		this.mobileNo=mobileNo;
		this.otp=otp;
	}
	Person(String email)
	{
		this.email=email;
	}
	public long getMobileNo()
	{
		return this.mobileNo;
	}
	public String getEmail()
	{
		return this.email;
	}
	public void setMobileNo(long mobileNo)
	{
		this.mobileNo=mobileNo;
	}
	public void setOtp(int otp)
	{
		this.otp=otp;
	}
	public void setEmail(String email)
	{
		this.email=email;
	}
	public void bookTrip(BookingApp b)
	{
		this.b = b;
	}
	
	public void bookSeat()
	{
		b.book();
	}
	
	public void cancelSeat()
	{
		b.cancel();
	}
	
	public void transactionDetails()
	{
		b.details();
	}
	
	public String getUserName()
	{
		return this.userName;
	}
	public void setUsername(String username)
	{
		this.userName=username;
	}
	public void setPassword(String password)
	{
		this.password=password;
	}

}
