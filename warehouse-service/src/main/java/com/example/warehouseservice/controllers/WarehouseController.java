package com.example.warehouseservice.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/warehouses")
public class WarehouseController {

    @GetMapping("/medicines/{medicineId}")
    public ResponseEntity<?> getMedicine(
            @PathVariable Long medicineId
    ) {
        return ResponseEntity.ok(
                "medicineId: " + medicineId + "have 2 boxes"
        );
    }
}
