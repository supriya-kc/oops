package com.rcb.BookingAppsUsingOops;

import java.util.Scanner;

public class MainClass {
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		int n;
		do {
		System.out.println("1 - UserName And Password");
		System.out.println("2 - Mobile-Number And OTP");
		System.out.println("3 - E-mail");
		n = sc.nextInt();
		if(n==1)
		{
			Person p = loginApp();
			if(p!=null)
				accessObject(p);
			else
				System.out.println("sorry try once again");
		}
		else if(n==2)
		{
			Person p = logingByMobileNo();
			if(p!=null)
				accessObject(p);
			else
				System.out.println("sorry try once again");
		}
		else if(n==3)
		{
			Person p = loginByEmail();
			if(p!=null)
				accessObject(p);
			else
				System.out.println("sorry try once again");
		}
		else if(n==4)
			System.out.println("Exit From Login");
		else
			System.out.println("Try Again...");
			return;
		
		}while(n>4);
	}
	
	public static Person loginApp()
	{
		Person p = null;
		do {
		System.out.println("Enter UserName: ");
		String name = sc.nextLine();
		
		System.out.println("Enter Password: ");
		String password = sc.nextLine();
		if(name.equals("Supriya") && password.equals("Suppi@123"))
		{
			 p = new Person(name, password);
			System.out.println("Login SuccessFull...");
		}
		else
			System.out.println("Invalid Credentials Entered...Please Enter Valid Details");
		}while(p==null);
		return p;
	}
	
	public static Person logingByMobileNo()
	{
		Person p = null;
		do {
		System.out.println("Enter Mobile Number : ");
		long mobileNo=sc.nextLong();
		
		
		System.out.println("Enter OTP: ");
		int otp = sc.nextInt();
		if(mobileNo == 7204011833l && otp==1234)
		{
			 p = new Person(mobileNo,otp);
			System.out.println("Login SuccessFull...");
		}
		else
			System.out.println("Invalid Credentials Entered...Please Enter Valid Details");
		}while(p==null);
		return p;
	}
	public static Person loginByEmail()
	{
		Person p = null;
		
		do {
		System.out.println("Enter Email: ");
		String name = sc.nextLine();
		
		System.out.println("Enter Password: ");
		String password = sc.nextLine();
		if(name.equals("suppisupriyakc2020@gmail.com") && password.equals("Supriya@123"))
		{
			 p = new Person(name, password);
			System.out.println("Login SuccessFull...");
		}
		else
			System.out.println("Invalid Credentials Entered...Please Enter Valid Details");
		}while(p==null);
		return p;
	}
	
	public static void accessObject(Person p)
	{
			do {
			System.out.println("select option");
			System.out.println("1 - IRCTC\n2 - KSRTC\n3 - Uber \n4 - Exit");
			int n = sc.nextInt();
			switch(n)
			{
			case 1 : p.b = getDataForIRCTC(); 
			break;
			case 2 : p.b = getDataForKSRTC();
			break;
			case 3 : p.b = getDataForUber();
			break;
			case 4 : System.out.println("Exiting From A Application...");
			return;
			default : System.out.println("invalid option start once again");
			}
			if(p.b!=null)
			{
				p.bookTrip(p.b);
				p.bookSeat();
				p.transactionDetails();
				System.out.println("-----Thank You 😍😍Visit Again❤️❤️-----");
			}	
			}while(p.b==null);
	}
	public static IRCTC getDataForIRCTC()
	{
		System.out.println("Enter Source: ");
		String source = sc.next();
		System.out.println("Enter Destination: ");
		String destination = sc.next();
		System.out.println("Enter Kilometeres: ");
		int km = sc.nextInt();
		IRCTC i = new IRCTC(km,source,destination);
		return i;
	}
	public static KSRTC getDataForKSRTC()
	{
		System.out.println("Enter Source: ");
		String source = sc.nextLine();
		System.out.println("Enter Destination: ");
		String destination = sc.nextLine();
		System.out.println("Enter Kilometeres: ");
		int km = sc.nextInt();
		KSRTC k = new KSRTC(km,source,destination);
		return k;
	} 
	public static Uber getDataForUber()
	{
		System.out.println("Enter Source: ");
		String source = sc.nextLine();
		System.out.println("Enter Destination: ");
		String destination = sc.nextLine();
		System.out.println("Enter Kilometeres: ");
		int km = sc.nextInt();
		Uber u = new Uber(km,source,destination);
		return u;
	}

}
