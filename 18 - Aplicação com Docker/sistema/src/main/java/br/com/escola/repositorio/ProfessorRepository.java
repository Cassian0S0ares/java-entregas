package br.com.escola.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.escola.modelo.Professor;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {
}
