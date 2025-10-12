package br.com.rh.projeto.repository;

import br.com.rh.projeto.domain.Colaborador;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ColaboradorRepository extends JpaRepository<Colaborador,Long> {

    boolean findByCpf(Long cpf);
}
