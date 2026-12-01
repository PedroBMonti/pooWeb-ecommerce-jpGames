package controller.api;

import dto.JogoRequest;
import dto.JogoResponse;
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
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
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
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = JogoResponse.class))))
    @GetMapping
    public ResponseEntity<List<JogoResponse>> listar() {
        return ResponseEntity.ok(jogoService.listarTodos());
    }

    @Operation(summary = "Buscar jogo por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Jogo encontrado",
                    content = @Content(schema = @Schema(implementation = JogoResponse.class))),
            @ApiResponse(responseCode = "400", description = "ID inválido"),
            @ApiResponse(responseCode = "404", description = "Jogo não encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<JogoResponse> buscarPorId(
            @Parameter(description = "ID do jogo", example = "1")
            @PathVariable @Positive(message = "deve ser maior que zero") int id) {
        return ResponseEntity.ok(jogoService.buscarPorId(id));
    }

    @Operation(summary = "Cadastrar jogo (somente admin)")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Jogo criado",
                    content = @Content(schema = @Schema(implementation = JogoResponse.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "401", description = "Token ausente ou inválido"),
            @ApiResponse(responseCode = "403", description = "Perfil sem permissão"),
            @ApiResponse(responseCode = "404", description = "Categoria informada não existe")
    })
    @PostMapping
    public ResponseEntity<JogoResponse> cadastrar(@Valid @RequestBody JogoRequest dto) {
        JogoResponse jogoSalvo = jogoService.salvar(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(jogoSalvo.id())
                .toUri();

        return ResponseEntity.created(location).body(jogoSalvo);
    }

    @Operation(summary = "Atualizar jogo (somente admin)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Jogo atualizado",
                    content = @Content(schema = @Schema(implementation = JogoResponse.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "401", description = "Token ausente ou inválido"),
            @ApiResponse(responseCode = "403", description = "Perfil sem permissão"),
            @ApiResponse(responseCode = "404", description = "Jogo ou categoria não encontrado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<JogoResponse> atualizar(
            @Parameter(description = "ID do jogo", example = "1")
            @PathVariable @Positive(message = "deve ser maior que zero") int id,
            @Valid @RequestBody JogoRequest dto) {
        return ResponseEntity.ok(jogoService.atualizar(id, dto));
    }

    @Operation(summary = "Deletar jogo (somente admin)")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Jogo deletado"),
            @ApiResponse(responseCode = "400", description = "ID inválido"),
            @ApiResponse(responseCode = "401", description = "Token ausente ou inválido"),
            @ApiResponse(responseCode = "403", description = "Perfil sem permissão"),
            @ApiResponse(responseCode = "404", description = "Jogo não encontrado"),
            @ApiResponse(responseCode = "409", description = "Jogo já está em uma biblioteca de usuário")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(
            @Parameter(description = "ID do jogo", example = "1")
            @PathVariable @Positive(message = "deve ser maior que zero") int id) {
        jogoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}