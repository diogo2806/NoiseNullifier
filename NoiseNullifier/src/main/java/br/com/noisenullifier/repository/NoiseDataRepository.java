package br.com.noisenullifier.repository;

import br.com.noisenullifier.model.NoiseData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NoiseDataRepository extends JpaRepository<NoiseData, Long> {
}
