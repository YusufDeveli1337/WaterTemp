package org.example.watertemp.service;

import org.example.watertemp.entity.WaterQuality;
import org.example.watertemp.repo.WaterQualityRepo;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class WaterQualityServ {


        private final WaterQualityRepo repository;
        private final RestTemplate restTemplate;

        // FastAPI'nin çalıştığı mikroservis adresi
        private final String FASTAPI_URL = "http://localhost:8000/predict";

        public WaterQualityServ(WaterQualityRepo repository, RestTemplate restTemplate) {
            this.repository = repository;
            this.restTemplate = restTemplate;
        }

        public WaterQuality processAndPredict(WaterQuality data) {
            // 1. Python modelinin beklediği JSON / Vector formatını hazırla
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("Manganese", data.getManganese());
            requestBody.put("pH", data.getPh());
            requestBody.put("Turbidity", data.getTurbidity());
            requestBody.put("Chloride", data.getChloride());
            requestBody.put("Odor", data.getOdor());
            requestBody.put("Copper", data.getCopper());
            requestBody.put("TDS", data.getTds());

            try {
                // 2. FastAPI servisine HTTP POST isteği at ve tahmini al
                Map<String, Object> response = restTemplate.postForObject(FASTAPI_URL, requestBody, Map.class);

                if (response != null && response.containsKey("prediction")) {
                    // Örneğin Python 0 (Safe) veya 1 (Risky) dönebilir, bunu haritalandırıyoruz
                    String result = response.get("prediction").toString();
                    data.setPredictionResult(result.equals("0") ? "Safe" : "Risky");
                } else {
                    data.setPredictionResult("Unknown");
                }
            } catch (Exception e) {
                // FastAPI servis hatası durumu için varsayılan değer
                data.setPredictionResult("Prediction Service Unavailable");
            }

            // 3. Elde edilen sonucu ve girdileri veri tabanına kaydet
            return repository.save(data);
        }
    }

