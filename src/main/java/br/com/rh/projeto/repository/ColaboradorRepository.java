package br.com.rh.projeto.repository;

import br.com.rh.projeto.domain.Colaborador;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ColaboradorRepository extends JpaRepository<Colaborador,Long> {

    Optional<Colaborador> findByCpf(Long cpf);
}
