package br.com.higodev.apiempresa.domain.service;

import br.com.higodev.apiempresa.api.dto.UsuarioRequestDTO;
import br.com.higodev.apiempresa.api.dto.UsuarioResponseDTO;
import br.com.higodev.apiempresa.domain.model.Usuario;
import br.com.higodev.apiempresa.domain.repository.UsuarioRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public UsuarioResponseDTO cadastrar(UsuarioRequestDTO dto){
        if(usuarioRepository.existsByEmail(dto.email())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "E-mail já cadastrado");
        }

        Usuario novoUsuario = new Usuario();

        novoUsuario.setNome(dto.nome());
        novoUsuario.setEmail(dto.email());
        novoUsuario.setSenha(dto.senha());

        Usuario salvo = usuarioRepository.save(novoUsuario);

        return new UsuarioResponseDTO(salvo);
    }

    @Transactional(readOnly = true)
    public Page<UsuarioResponseDTO> listar(Pageable pageable){
        return usuarioRepository.findAll(pageable).map(UsuarioResponseDTO::new);
    }

    @Transactional(readOnly = true)
    public UsuarioResponseDTO buscarPorId(Long id){
        return usuarioRepository.findById(id).map(UsuarioResponseDTO::new).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado"));
    }
}
