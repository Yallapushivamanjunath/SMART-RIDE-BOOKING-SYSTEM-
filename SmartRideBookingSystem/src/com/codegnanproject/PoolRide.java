package com.codegnanproject;

public class PoolRide extends Ride {

	    public PoolRide(int rideId, double distance, double baseFare) {
	        super(rideId, distance, baseFare);
	    }

	    @Override
	    public double calculateFare() {
	        double fare = getBaseFare() + (getDistance() * 8);
	        fare = fare * 0.8; // 20% discount
	        return fare;
	    }
	}