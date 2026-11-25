package controller.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import exception.RecursoNaoEncontradoException;
import model.Jogo;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import service.JogoService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/jogos")
@Tag(name = "Jogos", description = "CRUD de jogos")
@Validated
public class JogoRestController {

    private final JogoService jogoService;

    public JogoRestController(JogoService jogoService) {
        this.jogoService = jogoService;
    }

    @Operation(summary = "Listar todos os jogos")
    @ApiResponse(responseCode = "200", description = "Jogos encontrados",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = Jogo.class))))
    @GetMapping
    public ResponseEntity<List<Jogo>> listar() {
        return ResponseEntity.ok(jogoService.listarTodos());
    }

    @Operation(summary = "Buscar jogo por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Jogo encontrado",
                    content = @Content(schema = @Schema(implementation = Jogo.class))),
            @ApiResponse(responseCode = "400", description = "ID inválido"),
            @ApiResponse(responseCode = "404", description = "Jogo não encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Jogo> buscarPorId(
            @Parameter(description = "ID do jogo", example = "1")
            @PathVariable @Positive(message = "deve ser maior que zero") int id) {
        return jogoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Jogo com id " + id + " não existe."));
    }

    @Operation(summary = "Cadastrar jogo")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Jogo criado",
                    content = @Content(schema = @Schema(implementation = Jogo.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos")
    })
    @PostMapping
    public ResponseEntity<Jogo> cadastrar(@Valid @RequestBody Jogo jogo) {
        Jogo jogoSalvo = jogoService.salvar(jogo);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(jogoSalvo.getId())
                .toUri();

        return ResponseEntity.created(location).body(jogoSalvo);
    }

    @Operation(summary = "Atualizar jogo")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Jogo atualizado",
                    content = @Content(schema = @Schema(implementation = Jogo.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "404", description = "Jogo não encontrado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Jogo> atualizar(
            @Parameter(description = "ID do jogo", example = "1")
            @PathVariable @Positive(message = "deve ser maior que zero") int id,
            @Valid @RequestBody Jogo jogo) {

        return ResponseEntity.ok(jogoService.atualizar(id, jogo));
    }

    @Operation(summary = "Deletar jogo")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Jogo deletado"),
            @ApiResponse(responseCode = "400", description = "ID inválido"),
            @ApiResponse(responseCode = "404", description = "Jogo não encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(
            @Parameter(description = "ID do jogo", example = "1")
            @PathVariable @Positive(message = "deve ser maior que zero") int id) {
        jogoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
