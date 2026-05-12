package com.cacaFantasmas.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cacaFantasmas.entity.Pessoa;
import com.cacaFantasmas.service.PessoaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping ("/pessoa")
public class PessoaController {
private final PessoaService pessoaService;
	
	public PessoaController (PessoaService pessoaService) {
		this.pessoaService = pessoaService;
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Pessoa>> getAllPessoa(){
		List<Pessoa> pessoas = pessoaService.getAllPessoa();
		return ResponseEntity.ok(pessoas);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Pessoa> getPessoaById (@PathVariable Long id){
		Pessoa pessoa = pessoaService.getPessoaById(id);
		if (pessoa !=null) {
			return ResponseEntity.ok(pessoa);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PostMapping("/")
	public ResponseEntity<Pessoa> criarPessoa(@RequestBody @Valid Pessoa pessoa){
		Pessoa criarPessoa = pessoaService.savePessoa(pessoa);
		return ResponseEntity.status(HttpStatus.CREATED).body(criarPessoa);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<Pessoa> alteraPessoa (@PathVariable @Valid Long id,
			@RequestBody Pessoa pessoa){
		Pessoa alteraPessoa = pessoaService.alteraPessoa(id, pessoa);
		if(alteraPessoa !=null) {
			return ResponseEntity.ok(alteraPessoa);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<Pessoa> deletePessoa (@PathVariable Long id){
		boolean deleted = pessoaService.deletePessoa(id);
		if(deleted) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}

}
