package dev.mantou.spring_lab.exception;

public class UserNotFoundException extends RuntimeException {

  public UserNotFoundException(Long id) {
    super("User not found: " + id);
  }
}
