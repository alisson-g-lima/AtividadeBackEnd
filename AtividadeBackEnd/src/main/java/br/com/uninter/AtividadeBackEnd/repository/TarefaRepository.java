package br.com.uninter.AtividadeBackEnd.repository;

import br.com.uninter.AtividadeBackEnd.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}