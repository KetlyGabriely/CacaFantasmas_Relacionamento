package com.cacaFantasmas.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Pessoa {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@OneToOne(fetch = FetchType.LAZY)
	private Cacador cacador;
	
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
	
}
