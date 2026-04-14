package com.codegnanproject;

public class PrimeRide extends Ride {

    public PrimeRide(int rideId, double distance, double baseFare) {
        super(rideId, distance, baseFare);
    }

    @Override
    public double calculateFare() {
        double fare = getBaseFare() + (getDistance() * 15);
        fare += 50;
        return fare;
    }
}