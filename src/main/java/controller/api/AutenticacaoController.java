package controller.api;

import dto.LoginRequest;
import dto.TokenResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import security.TokenServiceJWT;

@RestController
@RequestMapping("/api/login")
@Tag(name = "Autenticação", description = "Login e geração do token JWT")
public class AutenticacaoController {

    private final AuthenticationManager authenticationManager;
    private final TokenServiceJWT tokenService;

    public AutenticacaoController(AuthenticationManager authenticationManager, TokenServiceJWT tokenService) {
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    @Operation(summary = "Fazer login",
            description = "Devolve o token JWT para usar no cabeçalho Authorization: Bearer <token>")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Login realizado",
                    content = @Content(schema = @Schema(implementation = TokenResponse.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "401", description = "E-mail ou senha inválidos")
    })
    @PostMapping
    public ResponseEntity<TokenResponse> login(@Valid @RequestBody LoginRequest dto) {
        Authentication autenticacao = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.email(), dto.senha()));

        UserDetails usuario = (UserDetails) autenticacao.getPrincipal();

        String perfil = usuario.getAuthorities().stream()
                .findFirst()
                .map(permissao -> permissao.getAuthority().replace("ROLE_", ""))
                .orElse("");

        return ResponseEntity.ok(new TokenResponse(tokenService.gerarToken(usuario.getUsername(), perfil)));
    }
}