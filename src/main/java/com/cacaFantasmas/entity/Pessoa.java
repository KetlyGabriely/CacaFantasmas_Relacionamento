package com.cacaFantasmas.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

@Entity
public class Pessoa {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotNull(message = "O campo não pode estar vazio.")
	@NotBlank
	@Size (min = 10, max = 50, message = "O campo deve ter entre 10 e 50 caracteres")
	private String nomeCompleto;
	
	@NotNull(message = "O campo não pode estar vazio.")
	@NotBlank
	@Size(min = 10, max = 50, message = "O campo deve ter entre 10 e 50 caracteres")
	private String nomeDaMae;
	
	@NotNull(message = "O campo não pode estar vazio.")
	@Past(message = "A data deve ser anterior a data de hoje!")
	private LocalDate dataNasc;
	
	@NotNull(message = "O campo não pode estar vazio.")
	@NotBlank
	private String sexo;
	
	@NotNull(message = "O campo não pode estar vazio.")
	@NotBlank
	private String raca;
	
	public Pessoa() {
		
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNomeCompleto() {
		return nomeCompleto;
	}

	public void setNomeCompleto(String nomeCompleto) {
		this.nomeCompleto = nomeCompleto;
	}

	public String getNomeDaMae() {
		return nomeDaMae;
	}

	public void setNomeDaMae(String nomeDaMae) {
		this.nomeDaMae = nomeDaMae;
	}

	public LocalDate getDataNasc() {
		return dataNasc;
	}

	public void setDataNasc(LocalDate dataNasc) {
		this.dataNasc = dataNasc;
	}

	public String getSexo() {
		return sexo;
	}

	public void setSexo(String sexo) {
		this.sexo = sexo;
	}

	public String getRaca() {
		return raca;
	}

	public void setRaca(String raca) {
		this.raca = raca;
	}
	
}
