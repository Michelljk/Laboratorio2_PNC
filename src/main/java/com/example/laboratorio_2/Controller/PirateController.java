package com.example.laboratorio_2.Controller;


import com.example.laboratorio_2.Domain.entity.Pirate;
import com.example.laboratorio_2.Service.impl.PirateServiceimpl;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/pirates")
@AllArgsConstructor
public class PirateController {
    private final PirateServiceimpl pirateService;

    @PostMapping
    public ResponseEntity<Pirate> createPirate(@RequestBody Pirate pirate) {
        Pirate createdPirate = pirateService.createPirate(pirate);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdPirate);
    }

    @GetMapping
    public ResponseEntity<List<Pirate>> getAllPirates() {
        List<Pirate> pirates = pirateService.getAllPirates();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(pirates);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pirate> getPirateById(@PathVariable UUID id) {
        Optional<Pirate> pirate = pirateService.getPirateById(id);
        return pirate
                .map(value -> ResponseEntity
                        .status(HttpStatus.OK)
                        .body(value))
                .orElseGet(() -> ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pirate> updatePirate(@PathVariable UUID id, @RequestBody Pirate pirate) {
        Optional<Pirate> existingPirate = pirateService.getPirateById(id);
        if (existingPirate.isPresent()) {
            Pirate updatedPirate = pirateService.updatePirate(id, pirate);
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(updatedPirate);
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePirate(@PathVariable UUID id) {
        Optional<Pirate> existingPirate = pirateService.getPirateById(id);
        if (existingPirate.isPresent()) {
            pirateService.deletePirate(id);
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .build();
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .build();
        }
    }
}
