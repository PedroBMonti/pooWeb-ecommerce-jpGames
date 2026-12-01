package repository;

import model.Jogo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JogoRepository extends JpaRepository<Jogo, Integer> {

    List<Jogo> findByCategoria_Id(int categoriaId);

    boolean existsByCategoria_Id(int categoriaId);
}