package com.example.virtual_cellar_app.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Wine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "{wine.name.required}")
    @Size(max = 100)
    private String name;

    @NotBlank
    @Size(max = 50)
    private String country;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private WineType type;  // RED / WHITE / ROSE / SPARKLING

    @Min(1900) @Max(2100)
    private Integer vintage; // 年号

    @DecimalMax(value = "0", inclusive = true)
    @Digits(integer = 10, fraction = 2)
    private BigDecimal price;

    @Size(max = 1000)
    private String notes;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    void onCreate() { this.createdAt = this.updatedAt = LocalDateTime.now(); }
    @PreUpdate
    void onUpdate() { this.updatedAt = LocalDateTime.now(); }
}
