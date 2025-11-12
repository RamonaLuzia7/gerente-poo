package com.senai.backend.gerente

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.Column;   
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.JoinTable;   

@Entity
@Table(name = "tarefas")
   public class Tarefa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   @column (name= "id")
    private Intereger id;

    @column(name="nome")
    private String nome;
    
    @column(name="descricao")
    private String descricao;
    
    @ManyToMany(mappedBy = "tarefa")
    private List<Usuario> usuarios;
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }
    public void setUsuarios(List<Usuario> usuarios) {
        this.usuarios = usuarios;
    }

}
