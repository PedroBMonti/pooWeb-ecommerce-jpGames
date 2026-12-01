package controller.api;

import dto.BibliotecaResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Positive;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import service.BibliotecaService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/biblioteca")
@Tag(name = "Biblioteca", description = "Jogos do usuário logado (relação muitos-para-muitos entre usuário e jogo)")
@Validated
public class BibliotecaRestController {

    private final BibliotecaService bibliotecaService;

    public BibliotecaRestController(BibliotecaService bibliotecaService) {
        this.bibliotecaService = bibliotecaService;
    }

    @Operation(summary = "Listar os jogos da minha biblioteca")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Jogos da biblioteca",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = BibliotecaResponse.class)))),
            @ApiResponse(responseCode = "401", description = "Token ausente ou inválido")
    })
    @GetMapping
    public ResponseEntity<List<BibliotecaResponse>> listar(
            @Parameter(hidden = true) @AuthenticationPrincipal UserDetails logado) {
        return ResponseEntity.ok(bibliotecaService.listar(logado.getUsername()));
    }

    @Operation(summary = "Buscar um jogo da minha biblioteca")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Jogo encontrado na biblioteca",
                    content = @Content(schema = @Schema(implementation = BibliotecaResponse.class))),
            @ApiResponse(responseCode = "400", description = "ID inválido"),
            @ApiResponse(responseCode = "401", description = "Token ausente ou inválido"),
            @ApiResponse(responseCode = "404", description = "Jogo não está na biblioteca")
    })
    @GetMapping("/{jogoId}")
    public ResponseEntity<BibliotecaResponse> buscar(
            @Parameter(hidden = true) @AuthenticationPrincipal UserDetails logado,
            @Parameter(description = "ID do jogo", example = "1")
            @PathVariable @Positive(message = "deve ser maior que zero") int jogoId) {
        return ResponseEntity.ok(bibliotecaService.buscar(logado.getUsername(), jogoId));
    }

    @Operation(summary = "Adicionar um jogo à minha biblioteca")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Jogo adicionado à biblioteca",
                    content = @Content(schema = @Schema(implementation = BibliotecaResponse.class))),
            @ApiResponse(responseCode = "400", description = "ID inválido"),
            @ApiResponse(responseCode = "401", description = "Token ausente ou inválido"),
            @ApiResponse(responseCode = "404", description = "Jogo não encontrado"),
            @ApiResponse(responseCode = "409", description = "Jogo já está na biblioteca")
    })
    @PostMapping("/{jogoId}")
    public ResponseEntity<BibliotecaResponse> adicionar(
            @Parameter(hidden = true) @AuthenticationPrincipal UserDetails logado,
            @Parameter(description = "ID do jogo", example = "1")
            @PathVariable @Positive(message = "deve ser maior que zero") int jogoId) {
        BibliotecaResponse salvo = bibliotecaService.adicionar(logado.getUsername(), jogoId);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().build().toUri();

        return ResponseEntity.created(location).body(salvo);
    }

    @Operation(summary = "Remover um jogo da minha biblioteca")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Jogo removido da biblioteca"),
            @ApiResponse(responseCode = "400", description = "ID inválido"),
            @ApiResponse(responseCode = "401", description = "Token ausente ou inválido"),
            @ApiResponse(responseCode = "404", description = "Jogo não está na biblioteca")
    })
    @DeleteMapping("/{jogoId}")
    public ResponseEntity<Void> remover(
            @Parameter(hidden = true) @AuthenticationPrincipal UserDetails logado,
            @Parameter(description = "ID do jogo", example = "1")
            @PathVariable @Positive(message = "deve ser maior que zero") int jogoId) {
        bibliotecaService.remover(logado.getUsername(), jogoId);
        return ResponseEntity.noContent().build();
    }
}
