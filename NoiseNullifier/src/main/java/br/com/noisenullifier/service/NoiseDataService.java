package br.com.noisenullifier.service;

import br.com.noisenullifier.model.NoiseData;
import br.com.noisenullifier.repository.NoiseDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NoiseDataService {

    @Autowired
    private final NoiseDataRepository repository;

    public NoiseDataService(NoiseDataRepository repository) {
        this.repository = repository;
    }

    public NoiseData saveNoiseData(NoiseData data) {
        return repository.save(data);
    }

    public List<NoiseData> getAllNoiseData() {
        return repository.findAll();
    }
}
