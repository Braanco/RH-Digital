package br.com.rh.projeto.repository;

import br.com.rh.projeto.domain.Beneficio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BeneficioRepository extends JpaRepository<Beneficio, Long> {
    List<Beneficio> findByColaboradores_Id(Long colaboradorId);
}
