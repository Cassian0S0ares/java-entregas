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

import br.com.escola.modelo.Curso;
import br.com.escola.repositorio.CursoRepository;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    private final CursoRepository repositorio;

    public CursoController(CursoRepository repositorio) {
        this.repositorio = repositorio;
    }

    @GetMapping
    public List<Curso> listar() {
        return repositorio.findAll();
    }

    @PostMapping
    public Curso salvar(@RequestBody Curso curso) {
        return repositorio.save(curso);
    }

    @GetMapping("/{id}")
    public Curso buscar(@PathVariable Long id) {
        return repositorio.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repositorio.deleteById(id);
    }

    @PutMapping("/{id}")
    public Curso atualizar(@PathVariable Long id, @RequestBody Curso dados) {
        Curso curso = repositorio.findById(id).orElseThrow();
        curso.setNome(dados.getNome());
        curso.setCargaHoraria(dados.getCargaHoraria());
        return repositorio.save(curso);
    }
}
