package com.example.ola_clone.service;

import com.example.ola_clone.dto.CreateRideRequest;
import com.example.ola_clone.exception.BadRequestException;
import com.example.ola_clone.exception.NotFoundException;
import com.example.ola_clone.model.Ride;
import com.example.ola_clone.repository.RideShareRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class RideService {

    @Autowired
    private RideShareRepository rideRepository;

    public Ride createRide(CreateRideRequest request, String userId) {
        // create new ride with REQUESTED status
        Ride newRide = Ride.builder()
                .userId(userId)
                .pickupLocation(request.getPickupLocation())
                .dropLocation(request.getDropLocation())
                .status("REQUESTED")
                .createdAt(new Date())
                .build();

        return rideRepository.save(newRide);
    }

    public List<Ride> getPendingRides() {
        return rideRepository.findByStatus("REQUESTED");
    }

    public Ride acceptRide(String rideId, String driverId) {
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new NotFoundException("Ride not found"));

        // only accept if status is REQUESTED
        if (!"REQUESTED".equals(ride.getStatus())) {
            throw new BadRequestException("Ride not available for acceptance");
        }

        ride.setDriverId(driverId);
        ride.setStatus("ACCEPTED");

        return rideRepository.save(ride);
    }

    public Ride completeRide(String rideId) {
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new NotFoundException("Ride not found"));

        if (!ride.getStatus().equals("ACCEPTED")) {
            throw new BadRequestException("Ride must be ACCEPTED to complete");
        }

        ride.setStatus("COMPLETED");
        return rideRepository.save(ride);
    }

    public List<Ride> getUserRides(String userId) {
        return rideRepository.findByUserId(userId);
    }
}
