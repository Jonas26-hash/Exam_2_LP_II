package pe.edu.upeu.chavez.Carreras.exception;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private Map<String, Object> body(String code, String message) {
        return Map.of(
                "error", code,
                "message", message,
                "timestamp", new Date().getTime()
        );
    }

    // 404
    @ExceptionHandler({ResourceNotFoundException.class, EntityNotFoundException.class})
    public ResponseEntity<?> notFound(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(body("NOT_FOUND", ex.getMessage()));
    }

    // 400
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> validation(MethodArgumentNotValidException ex) {
        var details = ex.getBindingResult().getFieldErrors().stream()
                .map(f -> Map.of("field", f.getField(), "message", f.getDefaultMessage()))
                .toList();
        Map<String, Object> resp = new HashMap<>(body("VALIDATION", "Errores de validación"));
        resp.put("details", details);
        return ResponseEntity.badRequest().body(resp);
    }

    // 400
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<?> badRequest(BadRequestException ex) {
        return ResponseEntity.badRequest().body(body("BAD_REQUEST", ex.getMessage()));
    }

    // 409
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<?> integrity(DataIntegrityViolationException ex) {
        String msg = deepMessage(ex);


        if (msg.contains("ORA-00001")) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(body("UNIQUE_CONSTRAINT", "Registro duplicado (violación de UNIQUE)."));
        }
        if (msg.contains("ORA-02292")) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(body("FK_CONSTRAINT", "No se puede eliminar: existen registros asociados."));
        }

        if (msg.contains("ORA-02291")) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(body("FK_CONSTRAINT", "Referencia inválida: clave foránea no existe."));
        }

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(body("DATA_INTEGRITY", "Conflicto de integridad de datos."));
    }

    // 400
    @ExceptionHandler(org.springframework.http.converter.HttpMessageNotReadableException.class)
    public ResponseEntity<?> unreadable(org.springframework.http.converter.HttpMessageNotReadableException ex) {
        return ResponseEntity.badRequest().body(body("MALFORMED_JSON", "Cuerpo de la petición inválido o tipos incorrectos."));
    }

    // 500
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> fallback(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(body("INTERNAL_ERROR", "Ha ocurrido un error inesperado."));
    }

    private String deepMessage(Throwable t) {
        StringBuilder sb = new StringBuilder();
        while (t != null) {
            sb.append(t.getMessage()).append(" :: ");
            if (t.getCause() == t) break;
            t = t.getCause();
        }
        return sb.toString();
    }
}
