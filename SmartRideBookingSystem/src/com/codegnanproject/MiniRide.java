package com.codegnanproject;

public class MiniRide extends Ride {

    public MiniRide(int rideId, double distance, double baseFare) {
        super(rideId, distance, baseFare);
    }

    @Override
    public double calculateFare() {
        double fare = getBaseFare() + (getDistance() * 10);
        return fare;
    }
}  