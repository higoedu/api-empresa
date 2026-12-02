package br.com.higodev.apiempresa.api.dto;

import br.com.higodev.apiempresa.domain.model.Usuario;
import java.time.LocalDateTime;

public record UsuarioResponseDTO(
        Long id,
        String nome,
        String email,
        Boolean ativo,
        LocalDateTime criadoEm
) {
    public UsuarioResponseDTO(Usuario usuario) {
        this(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getAtivo(),
                usuario.getCriadoEm()
        );
    }
}
