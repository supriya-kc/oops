package com.rcb.BookingAppsUsingOops;

public class Uber extends BookingAppImplements{
	final int cabNo=17265;
	final double cabAmountPerKm=5;
	
	Uber(){}
	Uber(double km,String source,String destination)
	{
		super(km,source,destination);
	}
	
	@Override
	public void book()
	{
		System.out.println("You Can Book A Cab");
	}
	
	@Override
	public void cancel()
	{
		System.out.println("You Can Cancel A Cab Booking");
	}
	
	@Override
	public void details()
	{
		System.out.println("Source Is "+super.getSoure());
		System.out.println("Destination Is "+super.getDestination());
		System.out.println("Total Amount For Your Trip Is "+calculatePrice());
	}
	@Override
	public double calculatePrice()
	{
		double price =getKiloMeter()*cabAmountPerKm;
	    return price;
	}


}
