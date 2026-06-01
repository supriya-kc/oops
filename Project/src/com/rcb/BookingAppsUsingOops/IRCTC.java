package com.rcb.BookingAppsUsingOops;

public class IRCTC extends BookingAppImplements{
	final int trainNo=17265;
	final double trainAmountPerKm=5;
	IRCTC(double km,String source,String destination)
	{
		super(km,source,destination);
	}
	IRCTC()
	{
		super();
	}
	
	@Override
	public void book()
	{
		System.out.println("You Can Book A Train");
	}
	
	@Override
	public void cancel()
	{
		System.out.println("You Can Cancel A Train Ticket Booking");
	}
	
	@Override
	public void details()
	{
		System.out.println("Source Is "+super.getSoure());
		System.out.println("Destination Is "+super.getDestination());
		System.out.println("Train Number Is "+this.trainNo);
		System.out.println("Total Amount For Your Trip Is "+this.calculatePrice());
	}
	
	@Override
	public double calculatePrice()
	{
		return getKiloMeter()*this.trainAmountPerKm;
	     
	}

}
