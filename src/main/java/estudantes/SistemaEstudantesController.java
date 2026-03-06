package com.aula2.demo.estudantes;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class SistemaEstudantesController {

    // Cursos hardcoded
    private Map<Integer, String> cursos = new HashMap<>();

    // Estudantes hardcoded
    private Map<String, String> estudantes = new HashMap<>();

    public SistemaEstudantesController() {

        cursos.put(1, "Engenharia de Software");
        cursos.put(2, "Ciência da Computação");
        cursos.put(3, "Sistemas de Informação");
        cursos.put(4, "Análise e Desenvolvimento de Sistemas");
        cursos.put(5, "Engenharia da Computação");

        estudantes.put("2024001", "Matrícula: 2024001 | Nome: João Silva | Curso: Engenharia de Software | Semestre: 3");
        estudantes.put("2024002", "Matrícula: 2024002 | Nome: Maria Souza | Curso: Ciência da Computação | Semestre: 5");
        estudantes.put("2024003", "Matrícula: 2024003 | Nome: Pedro Santos | Curso: Sistemas de Informação | Semestre: 2");
    }

    // Endpoint 1 - Informações do sistema
    @GetMapping("/sistema/info")
    public String infoSistema() {
        return "Sistema de Estudantes\n" +
                "Versão: 1.0\n" +
                "Data/Hora: " + LocalDateTime.now() + "\n" +
                "Status: operacional";
    }

    // Endpoint 2 - Listar cursos
    @GetMapping("/cursos")
    public Map<Integer, String> listarCursos() {
        return cursos;
    }

    // Endpoint 3 - Buscar curso por ID
    @GetMapping("/cursos/{id}")
    public String buscarCurso(@PathVariable int id) {

        if (cursos.containsKey(id)) {
            return cursos.get(id);
        }

        return "Curso não encontrado";
    }

    // Endpoint 4 - Buscar estudante por matrícula
    @GetMapping("/estudantes/{matricula}")
    public String buscarEstudante(@PathVariable String matricula) {

        if (estudantes.containsKey(matricula)) {
            return estudantes.get(matricula);
        }

        return "Estudante não encontrado";
    }

    // Endpoint criativo - buscar estudantes por curso
    @GetMapping("/estudantes/curso/{curso}")
    public String buscarPorCurso(@PathVariable String curso) {

        StringBuilder resultado = new StringBuilder();

        estudantes.values().forEach(estudante -> {
            if (estudante.toLowerCase().contains(curso.toLowerCase())) {
                resultado.append(estudante).append("\n");
            }
        });

        if (resultado.length() == 0) {
            return "Nenhum estudante encontrado nesse curso";
        }

        return resultado.toString();
    }
}