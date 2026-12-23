package com.healthpredict.dto;
import jakarta.validation.constraints.*;
public final class Requests {
  public record Register(@NotBlank @Size(max=100) String fullName, @NotBlank @Email String email,
                         @NotNull @Size(min=8, max=72) String password) {}
  public record Login(@NotBlank String email, @NotBlank String password) {}
  public record Profile(@NotBlank @Size(max=100) String fullName, @Min(1) @Max(120) Integer age,
                        @Size(max=20) String gender) {}
}
