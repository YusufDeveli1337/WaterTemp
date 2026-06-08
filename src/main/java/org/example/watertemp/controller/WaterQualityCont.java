package org.example.watertemp.controller;


import jakarta.validation.Valid;
import org.example.watertemp.entity.WaterQuality;
import org.example.watertemp.service.WaterQualityServ;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/water-quality")
//@CrossOrigin(origins = "*") // İleride React bağlandığında hata vermemesi için CORS izni
public class WaterQualityCont{

    private final WaterQualityServ service;

    public WaterQualityCont(WaterQualityServ service) {
        this.service = service;
    }

    @PostMapping("/predict")
    public ResponseEntity<WaterQuality> checkWaterPotability(@Valid @RequestBody WaterQuality waterData) {
        // Gelen veriyi alır ve işlenmesi için servise gönderir
        WaterQuality processedData = service.processAndPredict(waterData);
        return ResponseEntity.ok(processedData);
    }
}
