package com.senai.backend.gerente

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.Column;   
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.JoinTable;   

@Entity
@Table(name = "usuario")
   public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   
    @column (name= "id")
    private Intereger id;

    @column(name="nome")
    private String nome;
    
    @column(name="descricao")
    private String descricao;

    @column(name="cpf")
    private String cpf;
    
    @column(name="data_nascimento")
    private String data_nascimento;
    
    @ManyToMany(mappedBy = "usuario")
    private List<Tarefa> tarefa;
    
  
    

}


 