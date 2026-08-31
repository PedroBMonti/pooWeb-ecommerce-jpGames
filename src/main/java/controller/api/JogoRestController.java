package controller.api;

import service.JogoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import model.Jogo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jogos")
@Tag(name = "Jogos", description = "CRUD de jogos")
public class JogoRestController {

    private final JogoService jogoService;

    public JogoRestController(JogoService jogoService) {
        this.jogoService = jogoService;
    }

    @Operation(summary = "Listar todos os jogos")
    @GetMapping
    public List<Jogo> listar() {
        return jogoService.listarTodos();
    }

    @Operation(summary = "Buscar jogo por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Jogo> buscarPorId(@PathVariable int id) {
        return jogoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Cadastrar jogo")
    @PostMapping
    public Jogo cadastrar(@RequestBody Jogo jogo) {
        return jogoService.salvar(jogo);
    }

    @Operation(summary = "Atualizar jogo")
    @PutMapping("/{id}")
    public Jogo atualizar(
            @PathVariable int id,
            @RequestBody Jogo jogo) {

        return jogoService.atualizar(id, jogo);
    }

    @Operation(summary = "Deletar jogo")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable int id) {
        jogoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}