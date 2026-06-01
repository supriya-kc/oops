package com.rcb.BookingAppsUsingOops;

public abstract class BookingAppImplements implements BookingApp {
	private String source;
	private String destination;
	private double km;
	BookingAppImplements(){}
	BookingAppImplements(double km,String source,String destination)
	{
		this.km=km;
		this.source=source;
		this.destination=destination;
	}
	
	public String getSoure()
	{
		return this.source;
	}
	public String getDestination()
	{
		return this.destination;
	}
	public double getKiloMeter()
	{
		return this.km;
	}
	public void setSource(String source)
	{
		this.source=source;
	}
	public void setDestination(String destination)
	{
		this.destination=destination;
	}

}
