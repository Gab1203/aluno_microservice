package org.example.aluno_api.controller;

import jakarta.validation.Valid;
import org.example.aluno_api.DTO.AlunoRequestDTO;
import org.example.aluno_api.DTO.AlunoResponseDTO;
import org.example.aluno_api.DTO.UpdateAlunoRequestDTO;
import org.example.aluno_api.service.AlunoService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/aluno")
public class AlunoController {

    private AlunoService alunoService;

    public AlunoController(AlunoService alunoService){
        this.alunoService = alunoService;
    }

    public URI location(AlunoResponseDTO alunoResponseDTO, UriComponentsBuilder uriBuilder){
        return uriBuilder.path("/api/v1/aluno/{id}").buildAndExpand(alunoResponseDTO.id()).toUri();
    }

    @PostMapping
    public ResponseEntity<AlunoResponseDTO> criarAluno(
            @Valid @RequestBody AlunoRequestDTO request,
            UriComponentsBuilder uriBuilder
            ){

        AlunoResponseDTO  alunoResponseDTO = alunoService.criarAluno(request);

        URI uri = location(alunoResponseDTO, uriBuilder);
        return ResponseEntity.created(uri).body(alunoResponseDTO);
    }

    @GetMapping
    public ResponseEntity<Page<AlunoResponseDTO>> buscarTodosAlunos(Pageable filtros){
        return ResponseEntity.ok(alunoService.buscarTodosAlunos(filtros));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlunoResponseDTO> buscarAluno(Long id){
        return ResponseEntity.ok(alunoService.buscarAluno(id));
    }

    @PutMapping
    public ResponseEntity<AlunoResponseDTO> atualizarAluno(Long id, UpdateAlunoRequestDTO request){
        return ResponseEntity.ok(alunoService.atualizarAluno(id, request));
    }

    @DeleteMapping
    public ResponseEntity<Void> deletarAluno(Long id){
        alunoService.deletarAluno(id);
        return ResponseEntity.noContent().build();
    }

}
