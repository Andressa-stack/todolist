package com.andressa.todolist.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.andressa.todolist.model.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
	//quero uma cópia dessa caixa de ferramentas, mas configurada especificamente pra mexer em Taref
}