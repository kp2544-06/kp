package com.example.ewaste.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.example.ewaste.model.Ewaste;
import com.example.ewaste.repository.EwasteRepository;

@Service
public class EwasteService {

    private final EwasteRepository repository;

    public EwasteService(EwasteRepository repository) {
        this.repository = repository;
    }

    public Ewaste save(Ewaste ewaste) {
        return repository.save(ewaste);
    }

    public List<Ewaste> getAll() {
        return repository.findAll();
    }

    public Ewaste update(Long id, Ewaste ewaste) {
        Ewaste updated = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));

        updated.setName(ewaste.getName());
        updated.setEmail(ewaste.getEmail());
        updated.setEwasteType(ewaste.getEwasteType());
        // ✅ Fix here
        updated.setPhone(ewaste.getPhone());
        updated.setAddress(ewaste.getAddress());

        return repository.save(updated);
    }


    public void delete(Long id) {
        repository.deleteById(id);
    }
}
