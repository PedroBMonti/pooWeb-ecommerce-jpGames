package security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
public class TokenServiceJWT {

    private static final String EMISSOR = "API JpGames";

    private final Algorithm algoritmo;
    private final long horasExpiracao;

    public TokenServiceJWT(@Value("${api.security.token.secret}") String segredo,
                           @Value("${api.security.token.expiracao-horas}") long horasExpiracao) {
        this.algoritmo = Algorithm.HMAC256(segredo);
        this.horasExpiracao = horasExpiracao;
    }

    public String gerarToken(String email, String perfil) {
        return JWT.create()
                .withIssuer(EMISSOR)
                .withSubject(email)
                .withClaim("ROLE", perfil)
                .withExpiresAt(Instant.now().plus(horasExpiracao, ChronoUnit.HOURS))
                .sign(algoritmo);
    }

    // Devolve o e-mail do token; se o token for inválido ou estiver expirado, lança JWTVerificationException
    public String obterEmail(String token) {
        return JWT.require(algoritmo)
                .withIssuer(EMISSOR)
                .build()
                .verify(token)
                .getSubject();
    }
}