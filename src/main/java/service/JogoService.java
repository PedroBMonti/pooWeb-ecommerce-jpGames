package service;

import dto.JogoRequest;
import dto.JogoResponse;
import exception.RecursoNaoEncontradoException;
import exception.RegraNegocioException;
import model.Jogo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import repository.BibliotecaRepository;
import repository.JogoRepository;

import java.util.List;

@Service
public class JogoService {

    private final JogoRepository jogoRepository;
    private final BibliotecaRepository bibliotecaRepository;
    private final CategoriaService categoriaService;

    public JogoService(JogoRepository jogoRepository,
                       BibliotecaRepository bibliotecaRepository,
                       CategoriaService categoriaService) {
        this.jogoRepository = jogoRepository;
        this.bibliotecaRepository = bibliotecaRepository;
        this.categoriaService = categoriaService;
    }

    @Transactional(readOnly = true)
    public List<JogoResponse> listarTodos() {
        return jogoRepository.findAll().stream()
                .map(JogoResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<JogoResponse> listarPorCategoria(int categoriaId) {
        categoriaService.buscarOuFalhar(categoriaId);

        return jogoRepository.findByCategoria_Id(categoriaId).stream()
                .map(JogoResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public JogoResponse buscarPorId(int id) {
        return JogoResponse.from(buscarOuFalhar(id));
    }

    @Transactional
    public JogoResponse salvar(JogoRequest dto) {
        Jogo jogo = new Jogo();
        preencher(jogo, dto);
        return JogoResponse.from(jogoRepository.save(jogo));
    }

    @Transactional
    public JogoResponse atualizar(int id, JogoRequest dto) {
        Jogo atual = buscarOuFalhar(id);
        preencher(atual, dto);
        return JogoResponse.from(jogoRepository.save(atual));
    }

    @Transactional
    public void deletar(int id) {
        Jogo atual = buscarOuFalhar(id);

        if (bibliotecaRepository.existsByJogo_Id(id)) {
            throw new RegraNegocioException(
                    "O jogo '" + atual.getTitulo() + "' está na biblioteca de usuários e não pode ser excluído.");
        }

        jogoRepository.delete(atual);
    }

    public Jogo buscarOuFalhar(int id) {
        return jogoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Jogo com id " + id + " não existe."));
    }

    private void preencher(Jogo jogo, JogoRequest dto) {
        jogo.setTitulo(dto.titulo());
        jogo.setDescricao(dto.descricao());
        jogo.setPreco(dto.preco());
        jogo.setCategoria(categoriaService.buscarOuFalhar(dto.categoriaId()));
        jogo.setUrlImagem(dto.urlImagem());
        jogo.setDesenvolvedora(dto.desenvolvedora());
        jogo.setRequisitosMinimos(dto.requisitosMinimos());
        jogo.setRequisitosRecomendados(dto.requisitosRecomendados());
    }
}