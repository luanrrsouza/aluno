package com.accenture.aluno.controller;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.accenture.aluno.model.Aluno;
import com.accenture.aluno.service.AlunoService;

@RestController
@Tag(name = "Aluno", description = "Endpoints para gerenciamento de alunos")
public class AlunoController {
    @Autowired
    AlunoService alunoService;

    @Operation(
            summary = "Lista todos os alunos",
            description = "Retorna todos os alunos cadastrados.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Alunos encontrados",
                            content = @Content(array = @ArraySchema(schema = @Schema(implementation = Aluno.class)))
                    )
            }
    )
    @GetMapping("/aluno")
    private List<Aluno> getAllAluno() {
        return alunoService.getAllAluno();
    }

    @Operation(
            summary = "Busca um aluno por ID",
            description = "Retorna os dados de um aluno especifico.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Aluno encontrado",
                            content = @Content(schema = @Schema(implementation = Aluno.class))
                    ),
                    @ApiResponse(responseCode = "404", description = "Aluno nao encontrado", content = @Content)
            }
    )
    @GetMapping("/aluno/{id}")
    private Aluno getAluno(@PathVariable("id") int id) {
        return alunoService.getAlunoById(id);
    }

    @Operation(
            summary = "Remove um aluno",
            description = "Remove um aluno pelo ID informado.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Aluno removido"),
                    @ApiResponse(responseCode = "404", description = "Aluno nao encontrado", content = @Content)
            }
    )
    @DeleteMapping("/aluno/{id}")
    private void deleteAluno(@PathVariable("id") int id) {
        alunoService.delete(id);
    }

    @Operation(
            summary = "Salva um aluno",
            description = "Cadastra ou atualiza os dados de um aluno.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Aluno salvo",
                            content = @Content(schema = @Schema(implementation = Aluno.class))
                    )
            }
    )
    @PostMapping("/aluno")
    private Aluno saveAluno(@RequestBody Aluno aluno) {
        return alunoService.saveOrUpdate(aluno);
    }
}
