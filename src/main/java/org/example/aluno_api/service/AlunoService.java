package org.example.aluno_api.service;

import jakarta.persistence.EntityNotFoundException;
import org.example.aluno_api.DTO.AlunoRequestDTO;
import org.example.aluno_api.DTO.AlunoResponseDTO;
import org.example.aluno_api.DTO.UpdateAlunoRequestDTO;
import org.example.aluno_api.model.Aluno;
import org.example.aluno_api.repository.AlunoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AlunoService {

    private final AlunoRepository alunos;

    public AlunoService(AlunoRepository alunos){
        this.alunos = alunos;
    }

    @Transactional
    public AlunoResponseDTO criarAluno(AlunoRequestDTO request){

        Aluno aluno = alunos.save(Aluno.builder().
                nome(request.nome()).matricula(request.matricula()).
                build());

        return new AlunoResponseDTO(aluno.getId(), aluno.getNome(), aluno.getMatricula());
    }

    public Page<AlunoResponseDTO> buscarTodosAlunos(Pageable filtros){
        return alunos.findAll(filtros).map(aluno ->
                new AlunoResponseDTO(aluno.getId(), aluno.getNome(), aluno.getMatricula()));
    }

    public AlunoResponseDTO buscarAluno(Long id){
        Aluno aluno = alunos.findById(id).orElseThrow(
                () -> new EntityNotFoundException("Aluno não encontrado!")
        );

        return new AlunoResponseDTO(aluno.getId(), aluno.getNome(), aluno.getMatricula());
    }

    @Transactional
    public AlunoResponseDTO atualizarAluno(Long id, UpdateAlunoRequestDTO request){

        Aluno aluno = alunos.findById(id).orElseThrow(
                () -> new EntityNotFoundException("Aluno não encontrado!")
        );

        aluno.setNome(request.nome());
        aluno.setMatricula(request.matricula());

        return new AlunoResponseDTO(aluno.getId(), aluno.getNome(), aluno.getMatricula());
    }

    @Transactional
    public void deletarAluno(Long id){
        Aluno aluno = alunos.findById(id).orElseThrow(
                () -> new EntityNotFoundException("Aluno não encontrado!")
        );
        alunos.delete(aluno);
    }
}
