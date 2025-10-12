package br.com.rh.projeto.repository;

import br.com.rh.projeto.domain.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface UsuarioRepository extends JpaRepository<Usuario,Long> {
}
