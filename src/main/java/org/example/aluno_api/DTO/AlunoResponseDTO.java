package org.example.aluno_api.DTO;

public record AlunoResponseDTO (
    Long id,
    String nome,
    Long matricula
){
}
