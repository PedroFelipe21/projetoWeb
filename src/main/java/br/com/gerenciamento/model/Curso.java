package br.com.gerenciamento.model;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Entity


public class Curso {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "id") // mapeia o nome do campo real
	  
	    private Long id;

	 @NotBlank(message="O nome é obrigatório")
	    @Column(name = "nomeC") // mapeia nomeC para nome
	    @NotNull
	    private String nome;
	 
	    @Column(name = "duracao")
	  
	    private Integer duracao;

     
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
     public Integer getDuracao() {
    	 return duracao;
     }
     public void setDuracao(Integer duracao) {
    	 this.duracao = duracao;
     }
}
