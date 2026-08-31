package service;

import model.Jogo;
import org.springframework.stereotype.Service;
import repository.JogoRepository;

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

    public Jogo atualizar(int id, Jogo jogo) {
        jogo.setId(id);
        return jogoRepository.save(jogo);
    }

    public void deletar(int id) {
        jogoRepository.deleteById(id);
    }
}