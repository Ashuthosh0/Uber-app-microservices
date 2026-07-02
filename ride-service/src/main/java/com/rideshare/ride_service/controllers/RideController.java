package com.rideshare.ride_service.controllers;

import com.rideshare.ride_service.dto.RideRequest;
import com.rideshare.ride_service.dto.RideResponse;
import com.rideshare.ride_service.model.Ride;
import com.rideshare.ride_service.services.RideService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/rides")
@Slf4j
public class RideController  {

    private RideService rideService;

    @Autowired
    RideController(RideService rideService){
        this.rideService = rideService;
    }
    @PostMapping("/request")
    public ResponseEntity<RideResponse> requestRide(@Valid @RequestBody RideRequest rideRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(rideService.requestRide(rideRequest));

    }

    @GetMapping("/{rideId")
    public ResponseEntity<RideResponse> getRideById(@Valid @PathVariable String rideId){
        return ResponseEntity.ok(rideService.getRideById(rideId));
    }

    @GetMapping("/rider/{rider}")
    public ResponseEntity<List<RideResponse>> getRidesByRider(@Valid @PathVariable String rider){
        return ResponseEntity.ok(rideService.getRidesByRider(rider));
    }

    @PutMapping("/{rideId}/start")
    public ResponseEntity<RideResponse> startRide(@Valid @PathVariable String rideId){
        return ResponseEntity.ok(rideService.startRide(rideId));
    }

    @PutMapping("/{rideId}/cancel")
    public ResponseEntity<RideResponse> cancelRide(@Valid @PathVariable String rideId){
        return ResponseEntity.ok(rideService.cancelRide(rideId));
    }

    @PutMapping("/{rideId}/complete")
    public ResponseEntity<RideResponse> completeRide(@Valid @PathVariable String rideId){
        return ResponseEntity.ok(rideService.completeRide(rideId));
    }
}
