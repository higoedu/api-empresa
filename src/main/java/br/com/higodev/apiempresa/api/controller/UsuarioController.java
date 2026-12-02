package br.com.higodev.apiempresa.api.controller;

import br.com.higodev.apiempresa.api.dto.UsuarioRequestDTO;
import br.com.higodev.apiempresa.api.dto.UsuarioResponseDTO;
import br.com.higodev.apiempresa.domain.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> cadastrar(@RequestBody @Valid UsuarioRequestDTO dto){
        UsuarioResponseDTO responseDTO = usuarioService.cadastrar(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
}
