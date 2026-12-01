package dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Schema(description = "Dados para o administrador atualizar um usuário")
public record UsuarioUpdateRequest(

        @NotBlank(message = "não pode ficar em branco")
        @Size(max = 100, message = "deve ter no máximo 100 caracteres")
        @Schema(description = "Nome completo do usuário", example = "João Pedro")
        String nome,

        @NotBlank(message = "não pode ficar em branco")
        @Email(message = "deve ser um e-mail válido")
        @Size(max = 100, message = "deve ter no máximo 100 caracteres")
        @Schema(description = "E-mail de acesso do usuário", example = "joao@email.com")
        String email,

        @NotBlank(message = "não pode ficar em branco")
        @Pattern(regexp = "admin|cliente", message = "deve ser admin ou cliente")
        @Schema(description = "Perfil de acesso", example = "cliente")
        String perfil,

        @Size(max = 50, message = "deve ter no máximo 50 caracteres")
        @Schema(description = "Apelido público do usuário", example = "JPMonti")
        String apelido,

        @Size(max = 255, message = "deve ter no máximo 255 caracteres")
        @Schema(description = "Caminho ou URL do avatar do usuário", example = "img/avatar1.png")
        String fotoUrl
) {
}