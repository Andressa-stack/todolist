package com.andressa.todolist.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.andressa.todolist.model.Tarefa;
import com.andressa.todolist.repository.TarefaRepository;

/*avisa ao Spring: "essa classe contém lógica de negócio, gerencie ela pra mim". Isso faz o Spring criar 
 * automaticamente um objeto dessa classe e deixar disponível pra ser usado em outras partes do código*/
@Service
public class TarefaService {
	
/*diz ao Spring: "preencha esse campo tarefaRepository 
 * automaticamente pra mim, com uma instância pronta do TarefaRepository".*/
    @Autowired
    private TarefaRepository tarefaRepository;

    public List<Tarefa> listarTodas() {
        return tarefaRepository.findAll();
    }

    public Tarefa salvar(Tarefa tarefa) {
    	if (tarefa.getTitulo() == null || tarefa.getTitulo().isBlank()) {
    	    throw new RuntimeException("Título não pode ser vazio");
    	}
        return tarefaRepository.save(tarefa);
    }

    public void deletar(Long id) {
        tarefaRepository.deleteById(id);
    }
    
    public Tarefa atualizar(Long id, Tarefa tarefaAtualizada) {
        Tarefa tarefa = tarefaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));

        tarefa.setTitulo(tarefaAtualizada.getTitulo());
        tarefa.setConcluida(tarefaAtualizada.isConcluida());

        return tarefaRepository.save(tarefa);
    }
}