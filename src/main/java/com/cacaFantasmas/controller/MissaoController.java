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

import com.cacaFantasmas.entity.Missao;
import com.cacaFantasmas.service.MissaoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping ("/missao")
public class MissaoController {
	
	private final MissaoService missaoService;
	
	public MissaoController (MissaoService missaoService) {
		this.missaoService = missaoService;
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Missao>> getAllMissao() {
		List<Missao> missoes = missaoService.getAllMissao();
		return ResponseEntity.ok(missoes);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Missao> getMissaoById (@PathVariable Long id) {
		Missao missao = missaoService.getMissaoById(id);
		if (missao !=null) {
			return ResponseEntity.ok(missao);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PostMapping("/")
	public ResponseEntity<Missao> criarMissao(@RequestBody @Valid Missao missao) {
		Missao criarMissao = missaoService.saveMissao(missao);
		return ResponseEntity.status(HttpStatus.CREATED).body(criarMissao);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Missao> alteraMissao(@PathVariable Long id, @RequestBody @Valid Missao missao) {
		Missao alteraMissao = missaoService.alteraMissao(id, missao);
		if (alteraMissao !=null) {
			return ResponseEntity.ok(alteraMissao);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Missao> deleteMissao (@PathVariable Long id) {
		boolean deleted = missaoService.deleteMissao(id);
		if (deleted) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}


}
