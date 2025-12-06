package com.example.ola_clone.controller;

import com.example.ola_clone.model.Ride;
import com.example.ola_clone.repository.UserRepository;
import com.example.ola_clone.service.RideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/driver")
public class DriverRideController {

    @Autowired
    private RideService rideService;

    @Autowired
    private UserRepository userRepository;

    private String getDriverId() {
        String username = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();
        return userRepository.findByUsername(username)
                .orElseThrow()
                .getId();
    }

    @GetMapping("/rides/requests")
    public List<Ride> getPendingRides() {
        return rideService.getPendingRides();
    }

    @PostMapping("/rides/{rideId}/accept")
    public Ride acceptRide(@PathVariable String rideId) {
        String driverId = getDriverId();
        return rideService.acceptRide(rideId, driverId);
    }
}
