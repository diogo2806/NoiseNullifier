package br.com.noisenullifier.controller;

import br.com.noisenullifier.model.NoiseData;
import br.com.noisenullifier.service.NoiseDataService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/noise")
public class NoiseDataController {
    private final NoiseDataService service;

    public NoiseDataController(NoiseDataService service) {
        this.service = service;
    }

    @PostMapping("/save")
    public NoiseData saveNoiseData(@RequestBody NoiseData data) {
        return service.saveNoiseData(data);
    }

    @GetMapping("/all")
    public List<NoiseData> getAllNoiseData() {
        return service.getAllNoiseData();
    }
}
