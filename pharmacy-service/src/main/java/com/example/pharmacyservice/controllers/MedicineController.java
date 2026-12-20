package com.example.pharmacyservice.controllers;

import com.example.pharmacyservice.clients.WarehouseClient;
import com.example.pharmacyservice.models.services.MedicineService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/medicines")
public class MedicineController {
    private final MedicineService medicineService;

    @GetMapping("/{medicineId}")
    public ResponseEntity<?> getMedicine(@PathVariable Long medicineId) {
        return ResponseEntity.ok(
                medicineService.getMedicineFromWareHouse(medicineId)
        );
    }
}
