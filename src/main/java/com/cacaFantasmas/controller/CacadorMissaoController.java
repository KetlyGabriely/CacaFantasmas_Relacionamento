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

import com.cacaFantasmas.entity.CacadorMissao;
import com.cacaFantasmas.service.CacadorMissaoService;

@RestController
@RequestMapping ("/cacador_missao")
public class CacadorMissaoController {
	
	private final CacadorMissaoService cacadorMissaoService;

	public CacadorMissaoController(CacadorMissaoService cacadorMissaoService) {
		this.cacadorMissaoService = cacadorMissaoService;
	}

	@GetMapping("/")
	public ResponseEntity<List<CacadorMissao>> getAllCacadorMissao() {
		List<CacadorMissao> CacadorMissoes = cacadorMissaoService.getAllCacadorMissao();
		return ResponseEntity.ok(CacadorMissoes);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<CacadorMissao> getCacadorMissaoById (@PathVariable Long id) {
		CacadorMissao cacadorMissao = cacadorMissaoService.getCacadorMissaoById(id);
		if (cacadorMissao !=null) {
			return ResponseEntity.ok(cacadorMissao);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PostMapping("/")
	public ResponseEntity<CacadorMissao> criarCacadorMissao(@RequestBody CacadorMissao cacadorMissao) {
		CacadorMissao criarCacadorMissao = cacadorMissaoService.saveCacadorMissao(cacadorMissao);
		return ResponseEntity.status(HttpStatus.CREATED).body(criarCacadorMissao);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<CacadorMissao> alteraCacadorMissao(@PathVariable Long id, @RequestBody CacadorMissao cacadorMissao) {
		CacadorMissao alteraCacadorMissao = cacadorMissaoService.alteraCacadorMissao(id, cacadorMissao);
		if (alteraCacadorMissao !=null) {
			return ResponseEntity.ok(alteraCacadorMissao);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteMissao (@PathVariable Long id) {
		boolean deleted = cacadorMissaoService.deleteCacadorMissao(id);
		if (deleted) {
			return ResponseEntity.ok().body("Apagado com Sucesso");
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
}
