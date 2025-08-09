package com.agroflow.central.controller;

import com.agroflow.central.model.Cosecha;
import com.agroflow.central.service.CosechaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/cosechas")
public class CosechaController {

    @Autowired
    private CosechaService cosechaService;

    @PostMapping
    public ResponseEntity<Cosecha> createCosecha(@RequestBody Cosecha cosecha) {
        // Validar que agricultorId, producto y toneladas no sean nulos
        if (cosecha.getAgricultorId() == null || cosecha.getProducto() == null || cosecha.getToneladas() == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        Cosecha savedCosecha = cosechaService.saveCosecha(cosecha.getAgricultorId(), cosecha.getProducto(), cosecha.getToneladas());
        cosechaService.publishNewCosechaEvent(savedCosecha); // Publicar evento
        return new ResponseEntity<>(savedCosecha, HttpStatus.CREATED);
    }

    // Endpoint para actualizar el estado de una cosecha (ej. desde el microservicio de facturación)
    @PutMapping("/{id}/estado")
    public ResponseEntity<Cosecha> updateCosechaStatus(@PathVariable UUID id, @RequestBody String estado) {
        try {
            Cosecha updatedCosecha = cosechaService.updateCosechaStatus(id, estado);
            return new ResponseEntity<>(updatedCosecha, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
