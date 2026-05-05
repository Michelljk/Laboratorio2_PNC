package com.example.laboratorio_2.Service.impl;

import com.example.laboratorio_2.Domain.entity.Pirate;
import com.example.laboratorio_2.Repository.PirateRepository;
import com.example.laboratorio_2.Service.PirateService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@AllArgsConstructor
public class PirateServiceimpl implements PirateService {
    private final PirateRepository pirateRepository;

    @Override
    public Pirate createPirate(Pirate pirate) {
        return pirateRepository.save(pirate);
    }

    @Override
    public List<Pirate> getAllPirates() {
        return pirateRepository.findAll();
    }

    @Override
    public Optional<Pirate> getPirateById(UUID id) {
        return pirateRepository.findById(id);
    }

    @Override
    public Pirate updatePirate(UUID id, Pirate pirate) {
        pirate.setId(id);
        return pirateRepository.save(pirate);
    }

    @Override
    public void deletePirate(UUID id) {
        pirateRepository.deleteById(id);
    }
}

