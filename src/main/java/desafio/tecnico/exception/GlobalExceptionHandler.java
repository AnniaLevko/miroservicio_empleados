package desafio.tecnico.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.converter.HttpMessageNotReadableException;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {

    //Handler para excepciones de validacion de datos de entrada
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("status", HttpStatus.BAD_REQUEST.value());

        body.put("errors", ex.getBindingResult().getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.toList())
        );

        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);

    }

    //Este handler usamos por ejemplo --> buscamos un empleado y no exista o no haya ningun empleado
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, Object>> handleResponseStatusException(ResponseStatusException ex) {
        Map<String, Object> body = new HashMap<>();
        
        body.put("status", ex.getStatusCode().value());
        body.put("message", ex.getReason());
        body.put("error", ex.getStatusCode().toString());

        return new ResponseEntity<>(body, ex.getStatusCode());
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, Object>> handleDatabaseSaveError(DataIntegrityViolationException ex) {
        Map<String, Object> body = new HashMap<>();
        
        body.put("status", HttpStatus.CONFLICT.value());
        body.put("message", "Error de integridad: " + ex.getMessage());
        
        return new ResponseEntity<>(body, HttpStatus.CONFLICT);
    }

    //Agregamos este handler para casos donde por ejemplo el usuario ingrese una cadena donde deberia ser un numero
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> handleJsonError(HttpMessageNotReadableException ex) {
        Map<String, Object> body = new HashMap<>();
        
        body.put("status", HttpStatus.BAD_REQUEST.value());
        body.put("message", "Asegurese de que los tipos de dato sean correctos.");
        
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
}
}
