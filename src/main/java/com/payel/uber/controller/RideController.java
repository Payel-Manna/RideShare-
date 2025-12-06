package com.payel.uber.controller;

import com.payel.uber.dto.ride.CreateRideRequest;
import com.payel.uber.model.Ride;
import com.payel.uber.service.RideService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class RideController {

    private final RideService rideService;

    public RideController(RideService rideService) {
        this.rideService = rideService;
    }

    // -----------------------------
    // USER: Request a ride
    // -----------------------------
    @PostMapping("/rides")
    public ResponseEntity<Ride> requestRide(@Valid @RequestBody CreateRideRequest request,
                                            Authentication authentication) {
        String userId = authentication.getName(); // username from JWT
        Ride ride = rideService.requestRide(userId, request);
        return ResponseEntity.ok(ride);
    }

    // -----------------------------
    // USER: View own rides
    // -----------------------------
    @GetMapping("/user/rides")
    public ResponseEntity<List<Ride>> getUserRides(Authentication authentication) {
        String userId = authentication.getName();
        List<Ride> rides = rideService.getUserRides(userId);
        return ResponseEntity.ok(rides);
    }

    // -----------------------------
    // DRIVER: View pending ride requests
    // -----------------------------
    @GetMapping("/driver/rides/requests")
    public ResponseEntity<List<Ride>> getPendingRides() {
        List<Ride> rides = rideService.getPendingRides();
        return ResponseEntity.ok(rides);
    }

    // -----------------------------
    // DRIVER: Accept ride
    // -----------------------------
    @PostMapping("/driver/rides/{rideId}/accept")
    public ResponseEntity<Ride> acceptRide(@PathVariable String rideId,
                                           Authentication authentication) {
        String driverId = authentication.getName();
        Ride ride = rideService.acceptRide(driverId, rideId);
        return ResponseEntity.ok(ride);
    }

    // -----------------------------
    // USER/DRIVER: Complete ride
    // -----------------------------
    @PostMapping("/rides/{rideId}/complete")
    public ResponseEntity<Ride> completeRide(@PathVariable String rideId,
                                             Authentication authentication) {
        String userIdOrDriverId = authentication.getName();
        Ride ride = rideService.completeRide(userIdOrDriverId, rideId);
        return ResponseEntity.ok(ride);
    }
}
