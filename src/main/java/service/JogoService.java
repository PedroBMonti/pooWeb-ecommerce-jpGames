package service;

import model.Jogo;
import org.springframework.stereotype.Service;
import repository.JogoRepository;
import exception.RecursoNaoEncontradoException;

import java.util.List;
import java.util.Optional;

@Service
public class JogoService {

    private final JogoRepository jogoRepository;

    public JogoService(JogoRepository jogoRepository) {
        this.jogoRepository = jogoRepository;
    }

    public List<Jogo> listarTodos() {
        return jogoRepository.findAll();
    }

    public Optional<Jogo> buscarPorId(int id) {
        return jogoRepository.findById(id);
    }

    public Jogo salvar(Jogo jogo) {
        return jogoRepository.save(jogo);
    }

    private Jogo buscarOuFalhar(int id) {
        return jogoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Jogo com id " + id + " não existe."));
    }

    public Jogo atualizar(int id, Jogo jogo) {
        Jogo atual = buscarOuFalhar(id);
        atual.setTitulo(jogo.getTitulo());
        atual.setDescricao(jogo.getDescricao());
        atual.setPreco(jogo.getPreco());
        atual.setCategoriaId(jogo.getCategoriaId());
        atual.setUrlImagem(jogo.getUrlImagem());
        atual.setDesenvolvedora(jogo.getDesenvolvedora());
        atual.setRequisitosMinimos(jogo.getRequisitosMinimos());
        atual.setRequisitosRecomendados(jogo.getRequisitosRecomendados());
        return jogoRepository.save(atual);
    }

    public void deletar(int id) {
        jogoRepository.delete(buscarOuFalhar(id));
    }
}
