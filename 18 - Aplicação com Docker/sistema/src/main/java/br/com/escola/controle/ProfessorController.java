package br.com.escola.controle;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.escola.modelo.Professor;
import br.com.escola.repositorio.ProfessorRepository;

@RestController
@RequestMapping("/professores")
public class ProfessorController {

    private final ProfessorRepository repositorio;

    public ProfessorController(ProfessorRepository repositorio) {
        this.repositorio = repositorio;
    }

    @GetMapping
    public List<Professor> listar() {
        return repositorio.findAll();
    }

    @PostMapping
    public Professor salvar(@RequestBody Professor professor) {
        return repositorio.save(professor);
    }

    @GetMapping("/{id}")
    public Professor buscar(@PathVariable Long id) {
        return repositorio.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repositorio.deleteById(id);
    }

    @PutMapping("/{id}")
    public Professor atualizar(@PathVariable Long id, @RequestBody Professor dados) {
        Professor professor = repositorio.findById(id).orElseThrow();
        professor.setNome(dados.getNome());
        professor.setEmail(dados.getEmail());
        return repositorio.save(professor);
    }
}
