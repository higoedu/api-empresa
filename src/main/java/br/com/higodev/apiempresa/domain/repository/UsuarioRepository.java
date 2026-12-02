package br.com.higodev.apiempresa.domain.repository;

import br.com.higodev.apiempresa.domain.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    boolean existsByEmail(String email);
}
