package service;

import model.Usuario;
import org.springframework.stereotype.Service;
import repository.UsuarioRepository;
import exception.RecursoNaoEncontradoException;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> buscarPorId(int id) {
        return usuarioRepository.findById(id);
    }

    public Usuario salvar(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    private Usuario buscarOuFalhar(int id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuario com id " + id + " não existe."));
    }

    public Usuario atualizar(int id, Usuario usuario) {
        Usuario atual = buscarOuFalhar(id);
        atual.setNome(usuario.getNome());
        atual.setEmail(usuario.getEmail());
        atual.setSenha(usuario.getSenha());
        atual.setPerfil(usuario.getPerfil());
        atual.setApelido(usuario.getApelido());
        atual.setFotoUrl(usuario.getFotoUrl());
        return usuarioRepository.save(atual);
    }

    public void deletar(int id) {
        usuarioRepository.delete(buscarOuFalhar(id));
    }

    public void cadastrarCliente(Usuario usuario) {
        usuario.setPerfil("cliente");
        usuarioRepository.save(usuario);
    }
}
