package br.com.escola.controle;

import br.com.escola.modelo.Curso;
import br.com.escola.repositorio.CursoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    private final CursoRepository repositorio;

    public CursoController(CursoRepository repositorio) {
        this.repositorio = repositorio;
    }

    @GetMapping
    public List<Curso> listarTodos() {
        return repositorio.findAll();
    }

    @GetMapping("/{id}")
    public Curso buscarPorId(@PathVariable Long id) {
        return repositorio.findById(id).orElse(null);
    }

    @PostMapping
    public Curso salvarNovo(@RequestBody Curso novoCurso) {
        return repositorio.save(novoCurso);
    }

    @PutMapping("/{id}")
    public Curso atualizar(@PathVariable Long id, @RequestBody Curso cursoAtualizado) {
        Curso cursoAntigo = repositorio.findById(id).orElse(null);
        if (cursoAntigo != null) {
            cursoAntigo.setNome(cursoAtualizado.getNome());
            cursoAntigo.setCargaHoraria(cursoAtualizado.getCargaHoraria());
            return repositorio.save(cursoAntigo);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repositorio.deleteById(id);
    }
}
