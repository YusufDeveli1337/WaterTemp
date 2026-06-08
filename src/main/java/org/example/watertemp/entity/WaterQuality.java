package org.example.watertemp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "water_quality_records")
public class WaterQuality {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @NotNull(message = "pH değeri boş bırakılamaz")
        private Double ph;
        @NotNull(message = "TDS değeri boş bırakılamaz")
        private Double tds;
        @NotNull(message = "Turbidity (Bulanıklık) değeri boş bırakılamaz")
        private Double turbidity;
        private Double manganese;
        private Double chloride;
        private Double odor;
        private Double copper;
        private String predictionResult; // FastAPI'den dönecek Safe/Risky sonucu
        private LocalDateTime createdAt;
//türkçe kısımlar düzeltilir
        @PrePersist
        protected void onCreate() {
            this.createdAt = LocalDateTime.now();
        }

    }
