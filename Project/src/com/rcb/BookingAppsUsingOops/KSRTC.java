package com.rcb.BookingAppsUsingOops;

public class KSRTC extends BookingAppImplements {
	final int busNo=17265;
	final double busAmountPerKm=5;
	
	KSRTC(){}
	KSRTC(double km,String source,String destination)
	{
		super(km,source,destination);
	}
	
	@Override
	public void book()
	{
		System.out.println("You Can Book A KSRTC bus");
	}
	
	@Override
	public void cancel()
	{
		System.out.println("You Can Cancel A Bus Booking");
	}
	
	@Override
	public void details()
	{
		System.out.println("Source Is "+super.getSoure());
		System.out.println("Destination Is "+super.getDestination());
		System.out.println("Bus Number Is "+this.busNo);
		System.out.println("Total Amount For Your Trip Is "+calculatePrice());
	}
	@Override
	public double calculatePrice()
	{
		double price =getKiloMeter()*busAmountPerKm;
	    return price;
	}

}
