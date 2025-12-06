package com.payel.uber.service.impl;

import com.payel.uber.dto.ride.CreateRideRequest;
import com.payel.uber.exception.BadRequestException;
import com.payel.uber.exception.NotFoundException;
import com.payel.uber.model.Ride;
import com.payel.uber.repository.RideRepository;
import com.payel.uber.service.RideService;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class RideServiceImpl implements RideService {
    private final RideRepository rideRepository;

    public RideServiceImpl(RideRepository rideRepository) {
        this.rideRepository = rideRepository;
    }
    @Override
    public Ride requestRide(String userId, CreateRideRequest request) {
        Ride ride = new Ride();
        ride.setUserId(userId);
        ride.setPickupLocation(request.getPickupLocation());
        ride.setDropLocation(request.getDropLocation());
        ride.setStatus("REQUESTED");
        ride.setCreatedAt(new Date());
        return rideRepository.save(ride);
    }

    @Override
    public List<Ride> getUserRides(String userId) {
        return rideRepository.findByUserId(userId);
    }

    @Override
    public List<Ride> getPendingRides() {
        return rideRepository.findByStatus("REQUESTED");
    }

    @Override
    public Ride acceptRide(String driverId, String rideId) {
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new NotFoundException("Ride not found"));

        if (!ride.getStatus().equals("REQUESTED")) {
            throw new BadRequestException("Ride is not in REQUESTED status");
        }

        ride.setDriverId(driverId);
        ride.setStatus("ACCEPTED");

        return rideRepository.save(ride);
    }

    @Override
    public Ride completeRide(String userIdOrDriverId, String rideId) {
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new NotFoundException("Ride not found"));

        if (!ride.getStatus().equals("ACCEPTED")) {
            throw new BadRequestException("Ride must be ACCEPTED to complete");
        }

        // Ensure either the driver or passenger is completing
        if (!ride.getUserId().equals(userIdOrDriverId) &&
                (ride.getDriverId() == null || !ride.getDriverId().equals(userIdOrDriverId))) {
            throw new BadRequestException("You are not authorized to complete this ride");
        }

        ride.setStatus("COMPLETED");
        return rideRepository.save(ride);
    }
}
