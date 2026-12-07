package br.com.escola.controle;

import br.com.escola.modelo.Professor;
import br.com.escola.repositorio.ProfessorRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/professores")
public class ProfessorController {

    private final ProfessorRepository repositorio;

    public ProfessorController(ProfessorRepository repositorio) {
        this.repositorio = repositorio;
    }

    @GetMapping
    public List<Professor> listarTodos() {
        return repositorio.findAll();
    }

    @GetMapping("/{id}")
    public Professor buscarPorId(@PathVariable Long id) {
        return repositorio.findById(id).orElse(null);
    }

    @PostMapping
    public Professor salvarNovo(@RequestBody Professor novoProfessor) {
        return repositorio.save(novoProfessor);
    }

    @PutMapping("/{id}")
    public Professor atualizar(@PathVariable Long id, @RequestBody Professor professorAtualizado) {
        Professor professorAntigo = repositorio.findById(id).orElse(null);
        if (professorAntigo != null) {
            professorAntigo.setNome(professorAtualizado.getNome());
            professorAntigo.setEmail(professorAtualizado.getEmail());
            return repositorio.save(professorAntigo);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repositorio.deleteById(id);
    }
}
