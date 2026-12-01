package controller.api;

import dto.CategoriaRequest;
import dto.CategoriaResponse;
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
import service.CategoriaService;
import service.JogoService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/categorias")
@Tag(name = "Categorias", description = "CRUD de categorias")
@Validated
public class CategoriaRestController {

    private final CategoriaService categoriaService;
    private final JogoService jogoService;

    public CategoriaRestController(CategoriaService categoriaService, JogoService jogoService) {
        this.categoriaService = categoriaService;
        this.jogoService = jogoService;
    }

    @Operation(summary = "Listar todas as categorias")
    @ApiResponse(responseCode = "200", description = "Categorias encontradas",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = CategoriaResponse.class))))
    @GetMapping
    public ResponseEntity<List<CategoriaResponse>> listar() {
        return ResponseEntity.ok(categoriaService.listarTodas());
    }

    @Operation(summary = "Buscar categoria por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Categoria encontrada",
                    content = @Content(schema = @Schema(implementation = CategoriaResponse.class))),
            @ApiResponse(responseCode = "400", description = "ID inválido"),
            @ApiResponse(responseCode = "404", description = "Categoria não encontrada")
    })
    @GetMapping("/{id}")
    public ResponseEntity<CategoriaResponse> buscarPorId(
            @Parameter(description = "ID da categoria", example = "1")
            @PathVariable @Positive(message = "deve ser maior que zero") int id) {
        return ResponseEntity.ok(categoriaService.buscarPorId(id));
    }

    @Operation(summary = "Listar os jogos de uma categoria")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Jogos da categoria",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = JogoResponse.class)))),
            @ApiResponse(responseCode = "400", description = "ID inválido"),
            @ApiResponse(responseCode = "404", description = "Categoria não encontrada")
    })
    @GetMapping("/{id}/jogos")
    public ResponseEntity<List<JogoResponse>> listarJogos(
            @Parameter(description = "ID da categoria", example = "1")
            @PathVariable @Positive(message = "deve ser maior que zero") int id) {
        return ResponseEntity.ok(jogoService.listarPorCategoria(id));
    }

    @Operation(summary = "Cadastrar categoria (somente admin)")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Categoria criada",
                    content = @Content(schema = @Schema(implementation = CategoriaResponse.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "401", description = "Token ausente ou inválido"),
            @ApiResponse(responseCode = "403", description = "Perfil sem permissão"),
            @ApiResponse(responseCode = "409", description = "Já existe uma categoria com esse nome")
    })
    @PostMapping
    public ResponseEntity<CategoriaResponse> cadastrar(@Valid @RequestBody CategoriaRequest dto) {
        CategoriaResponse categoriaSalva = categoriaService.salvar(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(categoriaSalva.id())
                .toUri();

        return ResponseEntity.created(location).body(categoriaSalva);
    }

    @Operation(summary = "Atualizar categoria (somente admin)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Categoria atualizada",
                    content = @Content(schema = @Schema(implementation = CategoriaResponse.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "401", description = "Token ausente ou inválido"),
            @ApiResponse(responseCode = "403", description = "Perfil sem permissão"),
            @ApiResponse(responseCode = "404", description = "Categoria não encontrada"),
            @ApiResponse(responseCode = "409", description = "Já existe uma categoria com esse nome")
    })
    @PutMapping("/{id}")
    public ResponseEntity<CategoriaResponse> atualizar(
            @Parameter(description = "ID da categoria", example = "1")
            @PathVariable @Positive(message = "deve ser maior que zero") int id,
            @Valid @RequestBody CategoriaRequest dto) {

        return ResponseEntity.ok(categoriaService.atualizar(id, dto));
    }

    @Operation(summary = "Deletar categoria (somente admin)")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Categoria deletada"),
            @ApiResponse(responseCode = "400", description = "ID inválido"),
            @ApiResponse(responseCode = "401", description = "Token ausente ou inválido"),
            @ApiResponse(responseCode = "403", description = "Perfil sem permissão"),
            @ApiResponse(responseCode = "404", description = "Categoria não encontrada"),
            @ApiResponse(responseCode = "409", description = "Categoria possui jogos cadastrados")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(
            @Parameter(description = "ID da categoria", example = "1")
            @PathVariable @Positive(message = "deve ser maior que zero") int id) {
        categoriaService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
