package com.cti.cadastro_usuario.business;

import com.cti.cadastro_usuario.infrastructure.entitys.Usuario;
import com.cti.cadastro_usuario.infrastructure.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public void salvarProduto(Usuario produto){
        repository.saveAndFlush(produto);
    }

    public Usuario buscarProdutoPorId(Integer id){
        return repository.findById(id).orElseThrow(
                () -> new RuntimeException("Id não encontrado")
        );
    }

    public void deletarProdutoPorId(Integer id){
        repository.deleteById(id);
    }

    public void atualizarProdutoPorId(Integer id, Usuario produto){
        Usuario usuarioEntity = repository.findById(id).orElseThrow(() ->
                new RuntimeException("Usuario não encontrado"));
        Usuario usuarioAtualizado = Usuario.builder()
                .preco(produto.getPreco() != null ? produto.getPreco() :
                        usuarioEntity.getPreco())
                .nome(produto.getNome() != null ? produto.getNome() :
                        usuarioEntity.getNome())
                .id(usuarioEntity.getId())
                .build();

        repository.saveAndFlush(usuarioAtualizado);
    }
}