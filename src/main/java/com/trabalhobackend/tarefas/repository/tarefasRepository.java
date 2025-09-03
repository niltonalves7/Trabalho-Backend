package com.trabalhobackend.tarefas.repository;

import com.trabalhobackend.tarefas.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface tarefasRepository extends JpaRepository<Tarefa, Long> {
}