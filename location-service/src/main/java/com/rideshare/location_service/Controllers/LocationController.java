package com.rideshare.location_service.Controllers;

import com.rideshare.location_service.Services.LocationService;
import com.rideshare.location_service.dto.DriverLocationRequest;
import com.rideshare.location_service.dto.NearByDriverResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("api/vi/locations")
@Slf4j
public class LocationController {

    private final LocationService locationService;

    public LocationController(LocationService locationService){
        this.locationService=locationService;
    }
    @PostMapping("/drivers/update")
    public ResponseEntity<String> updateDriverLocation(@RequestBody DriverLocationRequest driverData){
        locationService.updateDriverLocation(driverData);
        return ResponseEntity.ok("Driver location updated successfully");

    }
    @GetMapping("/drivers/nearBy/")
    public ResponseEntity<List<NearByDriverResponse>> getNearByDrivers(
            @RequestParam double latitude,
            @RequestParam double longitude,
            @RequestParam(defaultValue = "5.0") double radius)
    {
        return ResponseEntity.ok(locationService.getNearByDrivers(latitude, longitude, radius));
    }

    @DeleteMapping("/drivers/{driverId}")
    public ResponseEntity<String> deleteDriver(@PathVariable String driverId){
        locationService.deleteDriver(driverId);
        return ResponseEntity.ok("Driver deleted Successfully");
    }
}
