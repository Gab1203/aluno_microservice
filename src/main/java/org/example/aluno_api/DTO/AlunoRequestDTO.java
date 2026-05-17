package org.example.aluno_api.DTO;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AlunoRequestDTO(
    @NotNull(message = "Matrícula não pode ser nula!")
    Long matricula,
    @NotBlank(message = "Nome não pode estar vazio!")
    String nome
) {
}
