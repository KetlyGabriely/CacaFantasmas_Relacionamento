package com.cacaFantasmas.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Cacador {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "pessoa_id")
	private Pessoa pessoa;
	
	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(name = "cacador_missao",
		joinColumns = @JoinColumn(name = "cacador_id"),
		inverseJoinColumns = @JoinColumn(name = "missao_id"))
	private List<Missao> missoes;
			
	
	@NotNull
	@NotBlank
	private String habilidade;

	@NotNull
	@NotBlank
	private String equipamento;

	@NotNull
    @NotBlank
    private String experiencia;

	@NotNull
    @NotBlank
    private String fraqueza;
}
