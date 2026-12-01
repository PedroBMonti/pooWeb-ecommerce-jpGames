package service;

import dto.BibliotecaResponse;
import exception.RecursoNaoEncontradoException;
import exception.RegraNegocioException;
import model.Biblioteca;
import model.Jogo;
import model.Usuario;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import repository.BibliotecaRepository;
import repository.UsuarioRepository;

import java.util.List;

@Service
public class BibliotecaService {

    private final BibliotecaRepository bibliotecaRepository;
    private final UsuarioRepository usuarioRepository;
    private final JogoService jogoService;

    public BibliotecaService(BibliotecaRepository bibliotecaRepository,
                             UsuarioRepository usuarioRepository,
                             JogoService jogoService) {
        this.bibliotecaRepository = bibliotecaRepository;
        this.usuarioRepository = usuarioRepository;
        this.jogoService = jogoService;
    }

    @Transactional(readOnly = true)
    public List<BibliotecaResponse> listar(String emailLogado) {
        Usuario usuario = buscarUsuario(emailLogado);

        return bibliotecaRepository.findByUsuario_Id(usuario.getId()).stream()
                .map(BibliotecaResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public BibliotecaResponse buscar(String emailLogado, int jogoId) {
        Usuario usuario = buscarUsuario(emailLogado);
        return BibliotecaResponse.from(buscarOuFalhar(usuario.getId(), jogoId));
    }

    @Transactional
    public BibliotecaResponse adicionar(String emailLogado, int jogoId) {
        Usuario usuario = buscarUsuario(emailLogado);
        Jogo jogo = jogoService.buscarOuFalhar(jogoId);

        if (bibliotecaRepository.existsByUsuario_IdAndJogo_Id(usuario.getId(), jogoId)) {
            throw new RegraNegocioException("O jogo '" + jogo.getTitulo() + "' já está na sua biblioteca.");
        }

        return BibliotecaResponse.from(bibliotecaRepository.save(new Biblioteca(usuario, jogo)));
    }

    @Transactional
    public void remover(String emailLogado, int jogoId) {
        Usuario usuario = buscarUsuario(emailLogado);
        bibliotecaRepository.delete(buscarOuFalhar(usuario.getId(), jogoId));
    }

    private Biblioteca buscarOuFalhar(int usuarioId, int jogoId) {
        return bibliotecaRepository.findByUsuario_IdAndJogo_Id(usuarioId, jogoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "O jogo com id " + jogoId + " não está na sua biblioteca."));
    }

    private Usuario buscarUsuario(String email) {
        return usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário com e-mail " + email + " não existe."));
    }
}
