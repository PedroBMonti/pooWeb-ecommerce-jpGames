package service;

import dto.UsuarioRequest;
import dto.UsuarioResponse;
import dto.UsuarioUpdateRequest;
import exception.RecursoNaoEncontradoException;
import exception.RegraNegocioException;
import model.Usuario;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import repository.BibliotecaRepository;
import repository.UsuarioRepository;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final BibliotecaRepository bibliotecaRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository,
                          BibliotecaRepository bibliotecaRepository,
                          PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.bibliotecaRepository = bibliotecaRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<UsuarioResponse> listarTodos() {
        return usuarioRepository.findAll().stream()
                .map(UsuarioResponse::from)
                .toList();
    }

    public UsuarioResponse buscarPorId(int id) {
        return UsuarioResponse.from(buscarOuFalhar(id));
    }

    public UsuarioResponse buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email)
                .map(UsuarioResponse::from)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário com e-mail " + email + " não existe."));
    }

    public UsuarioResponse cadastrar(UsuarioRequest dto) {
        garantirEmailLivre(dto.email());

        Usuario usuario = new Usuario();
        usuario.setNome(dto.nome());
        usuario.setEmail(dto.email());
        usuario.setSenha(passwordEncoder.encode(dto.senha()));
        usuario.setPerfil("cliente");
        usuario.setApelido(dto.apelido());
        usuario.setFotoUrl(dto.fotoUrl());

        return UsuarioResponse.from(usuarioRepository.save(usuario));
    }

    public UsuarioResponse atualizar(int id, UsuarioUpdateRequest dto) {
        Usuario atual = buscarOuFalhar(id);

        if (!atual.getEmail().equalsIgnoreCase(dto.email())) {
            garantirEmailLivre(dto.email());
        }

        atual.setNome(dto.nome());
        atual.setEmail(dto.email());
        atual.setPerfil(dto.perfil());
        atual.setApelido(dto.apelido());
        atual.setFotoUrl(dto.fotoUrl());

        return UsuarioResponse.from(usuarioRepository.save(atual));
    }

    public void deletar(int id) {
        Usuario atual = buscarOuFalhar(id);

        if (bibliotecaRepository.existsByUsuario_Id(id)) {
            throw new RegraNegocioException(
                    "O usuário '" + atual.getEmail() + "' possui jogos na biblioteca e não pode ser excluído.");
        }

        usuarioRepository.delete(atual);
    }

    private Usuario buscarOuFalhar(int id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuario com id " + id + " não existe."));
    }

    private void garantirEmailLivre(String email) {
        if (usuarioRepository.existsByEmail(email)) {
            throw new RegraNegocioException("Já existe um usuário cadastrado com o e-mail " + email + ".");
        }
    }
}