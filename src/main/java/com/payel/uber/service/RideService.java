package com.payel.uber.service;

import com.payel.uber.dto.ride.CreateRideRequest;
import com.payel.uber.model.Ride;

import java.util.List;

public interface RideService {

    Ride requestRide(String userId, CreateRideRequest request);

    List<Ride> getUserRides(String userId);

    List<Ride> getPendingRides();

    Ride acceptRide(String driverId, String rideId);

    Ride completeRide(String userIdOrDriverId, String rideId);
}
