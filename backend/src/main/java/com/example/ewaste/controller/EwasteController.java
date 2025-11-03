package com.example.ewaste.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.ewaste.model.Ewaste;
import com.example.ewaste.service.EwasteService;

@RestController
@RequestMapping("/api/ewaste")
@CrossOrigin(origins = "http://localhost:5173")
public class EwasteController {

    @Autowired
    private EwasteService ewasteService;

    @PostMapping
    public Ewaste addEwaste(@RequestBody Ewaste ewaste) {
        return ewasteService.save(ewaste);
    }


    @GetMapping
    public List<Ewaste> getAll() {
        return ewasteService.getAll();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        ewasteService.delete(id);
    }

    @PutMapping("/{id}")
    public Ewaste update(@PathVariable Long id, @RequestBody Ewaste ewaste) {
        return ewasteService.update(id, ewaste);
    }
}
