package com.example.ola_clone.controller;

import jakarta.validation.Valid;
import com.example.ola_clone.dto.CreateRideRequest;
import com.example.ola_clone.model.Ride;
import com.example.ola_clone.repository.UserRepository;
import com.example.ola_clone.service.RideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class RideController {

    @Autowired
    private RideService rideService;

    @Autowired
    private UserRepository userRepository;

    private String getLoggedInUserId() {
        String username = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();
        return userRepository.findByUsername(username)
                .orElseThrow()
                .getId();
    }

    @PostMapping("/rides")
    public Ride createRide(@Valid @RequestBody CreateRideRequest request) {
        String userId = getLoggedInUserId();
        return rideService.createRide(request, userId);
    }

    @PostMapping("/rides/{rideId}/complete")
    public Ride completeRide(@PathVariable String rideId) {
        return rideService.completeRide(rideId);
    }

    @GetMapping("/user/rides")
    public List<Ride> getMyRides() {
        String userId = getLoggedInUserId();
        return rideService.getUserRides(userId);
    }
}
