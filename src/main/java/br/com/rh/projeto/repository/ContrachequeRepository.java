package br.com.rh.projeto.repository;

import br.com.rh.projeto.domain.Contracheque;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContrachequeRepository extends JpaRepository<Contracheque,Long> {
    List<Contracheque> findByColaboradorId(Long id);}
