package com.projetosPessoais.toDoList.repository;

import com.projetosPessoais.toDoList.entity.Tarefas;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<Tarefas, Long> {
}
