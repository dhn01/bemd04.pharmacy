package com.example.pharmacyservice.clients;

import com.example.pharmacyservice.models.dto.res.MedicineWarehouseRes;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "warehouse-service",
        path = "/api/v1/warehouses"
)
public interface WarehouseClient {

    @GetMapping("/medicines/{medicineId}")
    String getMedicineFromWareHouse(@PathVariable Long medicineId);
}
