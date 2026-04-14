package com.codegnanproject.service;

import com.codegnanproject.Ride;

public class RideService {
	public double calculateTotalRevenue(Ride[] rides)
	{
		double sum=0.0;
		for(Ride res:rides)
		{
			sum+=res.calculateFare();
		}
		return sum;
	}
	
	public Ride findHighestFareRide(Ride[] rides)
	{
		Ride r=null;
		double max=rides[0].calculateFare();
		for(Ride res:rides)
		{
			if(max< res.calculateFare())
			{
				max=res.calculateFare();
				r=res;
			}
		}
		return r;
	}

}