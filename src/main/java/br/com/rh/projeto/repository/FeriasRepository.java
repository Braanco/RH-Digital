package br.com.rh.projeto.repository;

import br.com.rh.projeto.domain.Ferias;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FeriasRepository extends JpaRepository<Ferias,Long> {
    Optional<Ferias> findById(Long id);
}
