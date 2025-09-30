package com.cti.cadastro_usuario.controller;

import com.cti.cadastro_usuario.business.UsuarioService;
import com.cti.cadastro_usuario.infrastructure.entitys.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
public class UsuarioController {
    private final UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<Void> salvarProduto(@RequestBody Usuario usuario){
        usuarioService.salvarProduto(usuario);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Usuario> buscarProdutoPorId(@RequestParam Integer id){
        return ResponseEntity.ok(usuarioService.buscarProdutoPorId(id));
    }

    @DeleteMapping
    public ResponseEntity<Void> deletarProdutoPorId(@RequestParam Integer id){
        usuarioService.deletarProdutoPorId(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> atualizarProdutoPorId(@RequestParam Integer id,
                                                      @RequestBody Usuario usuario){
        usuarioService.atualizarProdutoPorId(id, usuario);
        return ResponseEntity.ok().build();
    }
}
