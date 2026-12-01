package dev.mantou.spring_lab.exception;

import dev.mantou.spring_lab.dto.response.ApiError;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

  private static final Logger log = LoggerFactory.getLogger(
    GlobalExceptionHandler.class
  );

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ApiError> handleValidation(
    MethodArgumentNotValidException ex
  ) {
    String message = ex
      .getBindingResult()
      .getFieldErrors()
      .get(0)
      .getDefaultMessage();

    return ResponseEntity.badRequest().body(
      new ApiError(400, "VALIDATION_ERROR", message)
    );
  }

  @ExceptionHandler(EmailAlreadyExistsException.class)
  public ResponseEntity<ApiError> handleEmailAlreadyExists(
    EmailAlreadyExistsException ex
  ) {
    return ResponseEntity.status(HttpStatus.CONFLICT).body(
      new ApiError(409, "EMAIL_ALREADY_EXISTS", ex.getMessage())
    );
  }

  @ExceptionHandler(DataIntegrityViolationException.class)
  public ResponseEntity<ApiError> handleDataIntegrityViolation(
    DataIntegrityViolationException ex
  ) {
    log.warn("Database constraint violation", ex);

    return ResponseEntity.status(HttpStatus.CONFLICT).body(
      new ApiError(
        409,
        "DATA_INTEGRITY_VIOLATION",
        "The request conflicts with existing data"
      )
    );
  }

  @ExceptionHandler(UserNotFoundException.class)
  public ResponseEntity<ApiError> handleUserNotFound(UserNotFoundException ex) {
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
      new ApiError(404, "USER_NOT_FOUND", ex.getMessage())
    );
  }

  @ExceptionHandler(NoResourceFoundException.class)
  public ResponseEntity<ApiError> handleNotFound(NoResourceFoundException ex) {
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
      new ApiError(404, "NOT_FOUND", "Resource not found")
    );
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ApiError> handleUnexpected(Exception ex) {
    log.error("Unexpected server error", ex);

    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
      new ApiError(500, "INTERNAL_ERROR", "Internal server error")
    );
  }
}
