package service;

import model.Categoria;
import org.springframework.stereotype.Service;
import repository.CategoriaRepository;
import exception.RecursoNaoEncontradoException;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<Categoria> listarTodas() {
        return categoriaRepository.findAll();
    }

    public Optional<Categoria> buscarPorId(int id) {
        return categoriaRepository.findById(id);
    }

    public Categoria salvar(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    private Categoria buscarOuFalhar(int id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria com id " + id + " não existe."));
    }

    public Categoria atualizar(int id, Categoria categoria) {
        Categoria atual = buscarOuFalhar(id);
        atual.setNome(categoria.getNome());
        return categoriaRepository.save(atual);
    }

    public void deletar(int id) {
        categoriaRepository.delete(buscarOuFalhar(id));
    }
}
