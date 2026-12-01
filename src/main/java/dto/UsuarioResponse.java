package dto;

import io.swagger.v3.oas.annotations.media.Schema;
import model.Usuario;

@Schema(description = "Usuário retornado pela API (nunca inclui a senha)")
public record UsuarioResponse(

        @Schema(description = "Identificador único do usuário", example = "1")
        int id,

        @Schema(description = "Nome completo do usuário", example = "João Pedro")
        String nome,

        @Schema(description = "E-mail de acesso do usuário", example = "joao@email.com")
        String email,

        @Schema(description = "Perfil de acesso (cliente ou admin)", example = "cliente")
        String perfil,

        @Schema(description = "Apelido público do usuário", example = "JPMonti")
        String apelido,

        @Schema(description = "Caminho ou URL do avatar do usuário", example = "img/avatar1.png")
        String fotoUrl
) {

    public static UsuarioResponse from(Usuario usuario) {
        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getPerfil(),
                usuario.getApelido(),
                usuario.getFotoUrl());
    }
}