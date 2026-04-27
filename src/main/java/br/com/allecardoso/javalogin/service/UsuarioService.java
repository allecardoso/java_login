package br.com.allecardoso.javalogin.service;

import br.com.allecardoso.javalogin.dto.UsuarioRequest;
import br.com.allecardoso.javalogin.dto.UsuarioResponse;
import br.com.allecardoso.javalogin.entity.Usuario;
import br.com.allecardoso.javalogin.exception.NotFoundException;
import br.com.allecardoso.javalogin.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponse> listar() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public UsuarioResponse buscar(UUID id) {
        return toResponse(findOrThrow(id));
    }

    @Transactional
    public UsuarioResponse criar(UsuarioRequest req) {
        var u = new Usuario();
        u.setUsername(req.username());
        u.setEmail(req.email());
        u.setNome(req.nome());
        return toResponse(repository.save(u));
    }

    @Transactional
    public UsuarioResponse atualizar(UUID id, UsuarioRequest req) {
        var u = findOrThrow(id);
        u.setUsername(req.username());
        u.setEmail(req.email());
        u.setNome(req.nome());
        return toResponse(repository.save(u));
    }

    @Transactional
    public void excluir(UUID id) {
        var u = findOrThrow(id);
        repository.delete(u);
    }

    private Usuario findOrThrow(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado: " + id));
    }

    private UsuarioResponse toResponse(Usuario u) {
        return new UsuarioResponse(
                u.getId(),
                u.getUsername(),
                u.getEmail(),
                u.getNome(),
                u.getCreatedAt(),
                u.getUpdatedAt()
        );
    }
}
