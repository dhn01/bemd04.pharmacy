package com.example.inventoryservice.models.repositories;

import com.example.inventoryservice.models.entities.Medicine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicineRepository extends JpaRepository<Medicine,String> {

    @Modifying
    @Query("""
        UPDATE Medicine m
        SET m.stock = m.stock - :quantity
        WHERE m.id = :medicineId
          AND m.stock >= :quantity
    """)
    int decreaseStock(
            @Param("medicineId") String medicineId,
            @Param("quantity") Integer quantity
    );
}
