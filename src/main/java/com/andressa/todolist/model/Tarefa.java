package com.andressa.todolist.model;

/*Importa as anotacoes do JPA (a biblioteca que faz a 
 * ponte entre suas classes Java e as tabelas do banco de dados). 
 * Sem esses imports, o Java não reconheceria @Entity, @Id, etc.*/
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/*
 Entity diz ao Spring/Hibernate: "essa classe representa uma tabela no banco". Automaticamente, 
 ele vai criar uma tabela chamada tarefa, com uma coluna pra cada atributo da classe.
*/
@Entity
public class Tarefa {
/*
 Id — marca esse campo como a chave primária da tabela (o identificador que nunca se repete).
 GeneratedValue(strategy = GenerationType.IDENTITY) — diz que o próprio banco de dados 
 gera esse número automaticamente (1, 2, 3, 4...) toda vez que uma tarefa nova é salva. 
*/
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String titulo;
    private boolean concluida;
    
    /* Construtor vazio — cria uma Tarefa sem preencher nada de início. 
     * Esse construtor é obrigatório para o JPA/Hibernate funcionar: por trás dos panos, 
     *ele usa esse construtor vazio pra montar o objeto antes de preencher os dados vindos do banco.
     * Se você tirar essa linha, a aplicação quebra. */
    public Tarefa() {
    }

    public Tarefa(String titulo, boolean concluida) {
        this.titulo = titulo;
        this.concluida = concluida;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }
}