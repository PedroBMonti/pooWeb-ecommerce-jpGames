package service;

import dto.CategoriaRequest;
import dto.CategoriaResponse;
import exception.RecursoNaoEncontradoException;
import exception.RegraNegocioException;
import model.Categoria;
import org.springframework.stereotype.Service;
import repository.CategoriaRepository;
import repository.JogoRepository;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final JogoRepository jogoRepository;

    public CategoriaService(CategoriaRepository categoriaRepository, JogoRepository jogoRepository) {
        this.categoriaRepository = categoriaRepository;
        this.jogoRepository = jogoRepository;
    }

    public List<CategoriaResponse> listarTodas() {
        return categoriaRepository.findAll().stream()
                .map(CategoriaResponse::from)
                .toList();
    }

    public CategoriaResponse buscarPorId(int id) {
        return CategoriaResponse.from(buscarOuFalhar(id));
    }

    public CategoriaResponse salvar(CategoriaRequest dto) {
        // entidade nova (id 0): um POST nunca pode atualizar uma categoria existente
        Categoria categoria = new Categoria();
        categoria.setNome(dto.nome());
        return CategoriaResponse.from(categoriaRepository.save(categoria));
    }

    public Categoria buscarOuFalhar(int id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria com id " + id + " não existe."));
    }

    public CategoriaResponse atualizar(int id, CategoriaRequest dto) {
        Categoria atual = buscarOuFalhar(id);
        atual.setNome(dto.nome());
        return CategoriaResponse.from(categoriaRepository.save(atual));
    }

    public void deletar(int id) {
        Categoria atual = buscarOuFalhar(id);

        if (jogoRepository.existsByCategoria_Id(id)) {
            throw new RegraNegocioException(
                    "A categoria '" + atual.getNome() + "' possui jogos cadastrados e não pode ser excluída.");
        }

        categoriaRepository.delete(atual);
    }
}
