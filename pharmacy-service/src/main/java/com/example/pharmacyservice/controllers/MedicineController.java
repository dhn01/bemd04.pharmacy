package com.example.pharmacyservice.controllers;

import com.example.pharmacyservice.clients.WarehouseClient;
import com.example.pharmacyservice.models.dto.req.SellMedicineRequest;
import com.example.pharmacyservice.models.services.MedicineService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping("/sell")
    public ResponseEntity<?> sellMedicine(@RequestBody SellMedicineRequest sellMedicineRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                medicineService.sellMedicine(sellMedicineRequest)
        );
    }
}
