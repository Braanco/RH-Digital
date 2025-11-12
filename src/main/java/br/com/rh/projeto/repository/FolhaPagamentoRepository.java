package br.com.rh.projeto.repository;

import br.com.rh.projeto.domain.Colaborador;
import br.com.rh.projeto.domain.FolhaPagamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FolhaPagamentoRepository extends JpaRepository<FolhaPagamento,Long> {
    Optional<FolhaPagamento> findByColaborador(Colaborador colaborador);
}
