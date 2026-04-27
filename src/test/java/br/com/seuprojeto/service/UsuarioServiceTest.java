package br.com.seuprojeto.service;

import br.com.seuprojeto.dto.UsuarioRequest;
import br.com.seuprojeto.entity.Usuario;
import br.com.seuprojeto.exception.NotFoundException;
import br.com.seuprojeto.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    UsuarioRepository repository;

    @InjectMocks
    UsuarioService service;

    @Test
    void deveCriarUsuarioComSucesso() {
        var req = new UsuarioRequest("jdoe", "jdoe@acme.com", "John Doe");

        var saved = new Usuario();
        saved.setId(UUID.randomUUID());
        saved.setUsername(req.username());
        saved.setEmail(req.email());
        saved.setNome(req.nome());

        when(repository.save(any(Usuario.class))).thenReturn(saved);

        var resp = service.criar(req);

        assertNotNull(resp.id());
        assertEquals("jdoe", resp.username());
        assertEquals("jdoe@acme.com", resp.email());
        assertEquals("John Doe", resp.nome());
        verify(repository, times(1)).save(any(Usuario.class));
    }

    @Test
    void deveLancarNotFoundAoBuscarInexistente() {
        var id = UUID.randomUUID();
        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> service.buscar(id));
    }
}
