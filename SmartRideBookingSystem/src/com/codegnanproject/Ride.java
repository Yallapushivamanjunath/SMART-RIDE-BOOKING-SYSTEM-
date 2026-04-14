package com.codegnanproject;
public abstract class Ride {
	
	private int rideId;
	private double distance;
	private double baseFare;
	
	public int getRideId() {
		return rideId;
	}

	public void setRideId(int rideId) {
		this.rideId = rideId;
	}

	public double getDistance() {
		return distance;
	}

	public void setDistance(double distance) {
		this.distance = distance;
	}

	public double getBaseFare() {
		return baseFare;
	}

	public void setBaseFare(double baseFare) {
		this.baseFare = baseFare;
	}
	
	public Ride(int rideId, double distance, double baseFare) {
		this.rideId = rideId;
		this.distance = distance;
		this.baseFare = baseFare;
	}
	

   public abstract double calculateFare();
   
}