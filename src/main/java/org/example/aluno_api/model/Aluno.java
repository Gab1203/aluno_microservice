package org.example.aluno_api.model;

import jakarta.persistence.*;
import lombok.*;

@Data
@Entity
@Table(name =  "alunos")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Aluno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "matricula", nullable = false)
    private Long matricula;

    @Column(name = "nome", nullable = false)
    private String nome;


}
