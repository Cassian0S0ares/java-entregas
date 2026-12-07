package br.com.escola.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.escola.modelo.Curso;

public interface CursoRepository extends JpaRepository<Curso, Long> {
}
