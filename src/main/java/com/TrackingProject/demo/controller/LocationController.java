package com.TrackingProject.demo.controller;

import com.TrackingProject.demo.dto.HistoryResponse;
import com.TrackingProject.demo.dto.LocationRequest;
import com.TrackingProject.demo.dto.NearbyPOIResponse;
import com.TrackingProject.demo.dto.POIResponse;
import com.TrackingProject.demo.service.LocationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/location")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // for frontend testing
public class LocationController {

    private final LocationService locationService;


    @PostMapping("/update")
    public POIResponse updateLocation(@RequestBody LocationRequest request) {
        return locationService.processLocation(request);
    }

    @GetMapping("/history/{userId}")
    public List<HistoryResponse> getHistory(@PathVariable Long userId) {
        return locationService.getUserHistory(userId);
    }

    @GetMapping("/pois")
    public List<NearbyPOIResponse> getNearbyPOIs(
            @RequestParam double latitude,
            @RequestParam double longitude
    ) {
        return locationService.getNearbyPOIs(latitude, longitude);
    }
}
