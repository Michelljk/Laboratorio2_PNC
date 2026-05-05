package com.example.laboratorio_2.Service;

import com.example.laboratorio_2.Domain.entity.Pirate;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PirateService {
    Pirate createPirate(Pirate pirate);
    List<Pirate> getAllPirates();
    Optional<Pirate> getPirateById(UUID id);
    Pirate updatePirate(UUID id, Pirate pirate);
    void deletePirate(UUID id);
}
