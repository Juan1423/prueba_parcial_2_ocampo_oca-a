package com.agroflow.central.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
public class Cosecha {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    private UUID agricultorId;
    private String producto;
    private Double toneladas;
    private String estado;
    private LocalDateTime creadoEn;

    // Constructor para inicializar campos por defecto
    public Cosecha(UUID agricultorId, String producto, Double toneladas) {
        this.agricultorId = agricultorId;
        this.producto = producto;
        this.toneladas = toneladas;
        this.creadoEn = LocalDateTime.now();
        this.estado = "REGISTRADA"; // Estado inicial
    }

    // Método para actualizar el estado
    public void updateEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
    }
}
