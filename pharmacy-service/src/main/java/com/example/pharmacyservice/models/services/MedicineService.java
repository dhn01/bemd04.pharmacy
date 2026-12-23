package com.example.pharmacyservice.models.services;

import com.example.pharmacyservice.models.dto.req.OrderEvent;
import com.example.pharmacyservice.models.dto.req.SellMedicineRequest;

public interface MedicineService {
    String getMedicineFromWareHouse(Long medicineId);

    OrderEvent sellMedicine(SellMedicineRequest sellMedicineRequest);
}
