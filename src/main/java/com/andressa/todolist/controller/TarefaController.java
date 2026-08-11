package com.andressa.todolist.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;

import com.andressa.todolist.model.Tarefa;
import com.andressa.todolist.service.TarefaService;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    @Autowired
    private TarefaService tarefaService;

    @GetMapping
    public List<Tarefa> listar() {
        return tarefaService.listarTodas();
    }

    @PostMapping
    public Tarefa criar(@RequestBody Tarefa tarefa) {
        return tarefaService.salvar(tarefa);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        tarefaService.deletar(id);
    }
    
    @PutMapping("/{id}")
    public Tarefa atualizar(@PathVariable Long id, @RequestBody Tarefa tarefa) {
        return tarefaService.atualizar(id, tarefa);
    }
}

/*RestController — avisa ao Spring que essa classe vai responder requisições HTTP, 
 e que os retornos dos métodos devem virar JSON automaticamente (sem essa anotação, o Spring 
 tentaria procurar uma página HTML pra mostrar, que é o comportamento padrão de um @Controller comum).*/
/*
RequestMapping("/tarefas") — define o "prefixo" da URL pra todos os endpoints dessa classe. 
Ou seja, tudo aqui vai começar com /tarefas
*/
/*
GetMapping — associa o método listar() a requisições GET /tarefas. Quando alguém acessa essa URL 
(ex: no navegador ou Postman), esse método roda e devolve a lista de tarefas em JSON.
*/
/*
 PostMapping — associa criar() a POST /tarefas. É usado quando alguém quer criar uma tarefa nova, 
 enviando os dados no corpo da requisição.
*/
/*
RequestBody Tarefa tarefa — pega o JSON que a pessoa enviou no corpo da requisição 
(ex: {"titulo": "Estudar Spring", "concluida": false}) e transforma automaticamente num objeto Tarefa 
(usando aquele construtor vazio + setters
*/
/*
DeleteMapping("/{id}") — associa deletar() a DELETE /tarefas/3 (por exemplo), 
onde 3 é o id da tarefa que deve ser removida.
*/
/*
PathVariable Long id — pega o valor que está na URL (o {id} do /{id}) e injeta como parâmetro no método.
*/




