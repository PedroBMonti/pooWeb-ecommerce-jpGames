package repository;

import model.Biblioteca;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BibliotecaRepository extends JpaRepository<Biblioteca, Integer> {

    List<Biblioteca> findByUsuario_Id(int usuarioId);

    Optional<Biblioteca> findByUsuario_IdAndJogo_Id(int usuarioId, int jogoId);

    boolean existsByUsuario_IdAndJogo_Id(int usuarioId, int jogoId);

    boolean existsByJogo_Id(int jogoId);

    boolean existsByUsuario_Id(int usuarioId);
}
