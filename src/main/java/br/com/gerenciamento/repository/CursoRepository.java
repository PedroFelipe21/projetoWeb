package br.com.gerenciamento.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.model.Curso;
import org.springframework.data.jpa.repository.Query;

public interface CursoRepository extends JpaRepository<Curso,Long>{

	@Query("SELECT n FROM Curso n WHERE UPPER(n.nome) = UPPER(:nome)")
	public Optional <Curso> findByNome(String nome);
	
	public List<Curso> findByNomeContainingIgnoreCase(String nome);
}
