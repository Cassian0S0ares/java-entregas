package br.com.escola.controle;

import br.com.escola.modelo.Aluno;
import br.com.escola.repositorio.AlunoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoRepository repositorio;

    public AlunoController(AlunoRepository repositorio) {
        this.repositorio = repositorio;
    }

    @GetMapping
    public List<Aluno> listarTodos() {
        return repositorio.findAll();
    }

    @PostMapping
    public Aluno salvarNovo(@RequestBody Aluno novoAluno) {
        return repositorio.save(novoAluno);
    }

    @GetMapping("/{id}")
    public Aluno buscarPorId(@PathVariable Long id) {
        return repositorio.findById(id).orElse(null);
    }
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repositorio.deleteById(id);
    }
    @PutMapping("/{id}")
    public Aluno atualizar(@PathVariable Long id, 
        @RequestBody Aluno alunoAtualizado) {
        Aluno alunoAntigo = repositorio.findById(id).orElse(null);
        if (alunoAntigo != null) {
            alunoAntigo.setNome(alunoAtualizado.getNome());
            alunoAntigo.setEmail(alunoAtualizado.getEmail());
            alunoAntigo.setCurso(alunoAtualizado.getCurso());
            return repositorio.save(alunoAntigo);
        }
        return null;
    }

}