package com.vehicleservice.controller;

import com.vehicleservice.model.Vehicle;
import com.vehicleservice.repository.VehicleRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/vehicles")
public class VehicleController {

    private final VehicleRepository vehicleRepository;

    public VehicleController(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    /**
     * GET /vehicles - Get all vehicles
     */
    @GetMapping
    public ResponseEntity<?> getAllVehicles() {
        try {
            List<Vehicle> vehicles = vehicleRepository.findAll();
            return ResponseEntity.ok(vehicles);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(errorResponse("An unexpected error occurred: " + e.getMessage()));
        }
    }

    /**
     * POST /vehicles - Create a vehicle
     */
    @PostMapping
    public ResponseEntity<?> createVehicle(@RequestBody(required = false) Map<String, Object> requestBody) {
        try {
            if (requestBody == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(errorResponse("Request body missing required attribute: vin"));
            }

            // Validate VIN is present
            if (!requestBody.containsKey("vin") || requestBody.get("vin") == null ||
                    requestBody.get("vin").toString().trim().isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(errorResponse("Request body missing required attribute: vin"));
            }

            String vin = requestBody.get("vin").toString();

            // Check if vehicle with same VIN already exists
            Optional<Vehicle> existingVehicle = vehicleRepository.findByVin(vin);
            if (existingVehicle.isPresent()) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body(errorResponse("Vehicle with VIN " + vin + " already exists. Existing vehicle ID: " + existingVehicle.get().getId()));
            }

            // Create new vehicle
            Vehicle vehicle = new Vehicle();
            vehicle.setVin(vin);

            if (requestBody.containsKey("nickName") && requestBody.get("nickName") != null) {
                vehicle.setNickName(requestBody.get("nickName").toString());
            }
            if (requestBody.containsKey("make") && requestBody.get("make") != null) {
                vehicle.setMake(requestBody.get("make").toString());
            }
            if (requestBody.containsKey("model") && requestBody.get("model") != null) {
                vehicle.setModel(requestBody.get("model").toString());
            }
            if (requestBody.containsKey("year") && requestBody.get("year") != null) {
                vehicle.setYear(requestBody.get("year").toString());
            }
            if (requestBody.containsKey("miles") && requestBody.get("miles") != null) {
                vehicle.setMiles(Long.valueOf(requestBody.get("miles").toString()));
            }

            Vehicle savedVehicle = vehicleRepository.save(vehicle);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedVehicle);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(errorResponse("An unexpected error occurred: " + e.getMessage()));
        }
    }

    /**
     * GET /vehicles/{id} - Retrieve a vehicle by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getVehicleById(@PathVariable Long id) {
        try {
            Optional<Vehicle> vehicle = vehicleRepository.findById(id);
            if (vehicle.isPresent()) {
                return ResponseEntity.ok(vehicle.get());
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(errorResponse("Vehicle with id: " + id + " not found."));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(errorResponse("An unexpected error occurred: " + e.getMessage()));
        }
    }

    /**
     * PATCH /vehicles/{id} - Update a vehicle (partial update)
     */
    @PatchMapping("/{id}")
    public ResponseEntity<?> updateVehicle(@PathVariable Long id,
                                           @RequestBody(required = false) Map<String, Object> requestBody) {
        try {
            if (requestBody == null || requestBody.isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(errorResponse("No request body."));
            }

            Optional<Vehicle> optionalVehicle = vehicleRepository.findById(id);
            if (optionalVehicle.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(errorResponse("Vehicle with id: " + id + " not found."));
            }

            Vehicle vehicle = optionalVehicle.get();

            // Apply partial updates
            if (requestBody.containsKey("nickName")) {
                vehicle.setNickName(requestBody.get("nickName") != null ? requestBody.get("nickName").toString() : null);
            }
            if (requestBody.containsKey("vin")) {
                vehicle.setVin(requestBody.get("vin") != null ? requestBody.get("vin").toString() : null);
            }
            if (requestBody.containsKey("make")) {
                vehicle.setMake(requestBody.get("make") != null ? requestBody.get("make").toString() : null);
            }
            if (requestBody.containsKey("model")) {
                vehicle.setModel(requestBody.get("model") != null ? requestBody.get("model").toString() : null);
            }
            if (requestBody.containsKey("year")) {
                vehicle.setYear(requestBody.get("year") != null ? requestBody.get("year").toString() : null);
            }
            if (requestBody.containsKey("miles")) {
                vehicle.setMiles(requestBody.get("miles") != null ? Long.valueOf(requestBody.get("miles").toString()) : null);
            }

            Vehicle updatedVehicle = vehicleRepository.save(vehicle);
            return ResponseEntity.ok(updatedVehicle);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(errorResponse("An unexpected error occurred: " + e.getMessage()));
        }
    }

    /**
     * DELETE /vehicles/{id} - Delete a vehicle
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteVehicle(@PathVariable Long id) {
        try {
            vehicleRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(errorResponse("An unexpected error occurred: " + e.getMessage()));
        }
    }

    /**
     * Helper method to create error response map
     */
    private Map<String, String> errorResponse(String message) {
        Map<String, String> error = new HashMap<>();
        error.put("message", message);
        return error;
    }
}
