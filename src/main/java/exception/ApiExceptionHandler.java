package exception;

import jakarta.validation.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<Map<String, String>> tratarRecursoNaoEncontrado(
            RecursoNaoEncontradoException exception) {

        return ResponseEntity.status(404).body(Map.of("erro", exception.getMessage()));
    }

    @ExceptionHandler(RegraNegocioException.class)
    public ResponseEntity<Map<String, String>> tratarRegraNegocio(
            RegraNegocioException exception) {

        return ResponseEntity.status(409).body(Map.of("erro", exception.getMessage()));
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<Map<String, String>> tratarCredenciaisInvalidas(
            BadCredentialsException exception) {

        return ResponseEntity.status(401).body(Map.of("erro", "E-mail ou senha inválidos."));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, String>> tratarIntegridade(
            DataIntegrityViolationException exception) {

        return ResponseEntity.status(409).body(Map.of("erro",
                "A operação viola a integridade dos dados: o registro está em uso ou já existe."));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, String>> tratarCorpoInvalido(
            HttpMessageNotReadableException exception) {

        return ResponseEntity.badRequest().body(Map.of("erro",
                "O corpo da requisição está ausente ou mal formatado."));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> tratarDadosInvalidos(
            MethodArgumentNotValidException exception) {

        Map<String, String> campos = new LinkedHashMap<>();
        exception.getBindingResult().getFieldErrors()
                .forEach(erro -> campos.put(erro.getField(), erro.getDefaultMessage()));

        Map<String, Object> resposta = new LinkedHashMap<>();
        resposta.put("erro", "Existem dados inválidos na requisição.");
        resposta.put("campos", campos);

        return ResponseEntity.badRequest().body(resposta);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Map<String, Object>> tratarParametrosInvalidos(
            ConstraintViolationException exception) {

        Map<String, String> campos = new LinkedHashMap<>();
        exception.getConstraintViolations()
                .forEach(erro -> campos.put(erro.getPropertyPath().toString(), erro.getMessage()));

        Map<String, Object> resposta = new LinkedHashMap<>();
        resposta.put("erro", "Existem dados inválidos na requisição.");
        resposta.put("campos", campos);

        return ResponseEntity.badRequest().body(resposta);
    }
}