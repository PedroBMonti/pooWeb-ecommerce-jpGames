package dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Token JWT gerado no login")
public record TokenResponse(

        @Schema(description = "Token para enviar no cabeçalho Authorization: Bearer <token>",
                example = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...")
        String token
) {
}