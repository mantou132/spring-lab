package dev.mantou.spring_lab.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserUpdateRequest(
  @NotBlank @Size(max = 100) String name,

  @NotBlank @Email @Size(max = 255) String email
) {}
