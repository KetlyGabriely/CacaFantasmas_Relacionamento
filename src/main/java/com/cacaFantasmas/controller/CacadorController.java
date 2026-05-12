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

import com.cacaFantasmas.entity.Cacador;
import com.cacaFantasmas.service.CacadorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping ("/cacador")
public class CacadorController {
	
	private final CacadorService cacadorService;
	
	public CacadorController (CacadorService cacadorService) {
		this.cacadorService = cacadorService;
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Cacador>> getAllCacador() {
		List<Cacador> cacadores = cacadorService.getAllCacador();
		return ResponseEntity.ok(cacadores);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Cacador> getCacadorById(@PathVariable Long id) {
		Cacador cacador = cacadorService.getCacadorById(id);
		if (cacador !=null) {
			return ResponseEntity.ok(cacador);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PostMapping("/")
	public ResponseEntity<Cacador> criarCacador(@RequestBody @Valid Cacador cacador) {
		Cacador criarCacador = cacadorService.saveCacador(cacador);
		return ResponseEntity.status(HttpStatus.CREATED).body(criarCacador);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Cacador> alteraCacador(@PathVariable Long id,
			@RequestBody  @Valid Cacador cacador) {
		Cacador alteraCacador = cacadorService.alteraCacador(id, cacador);
		if(alteraCacador !=null) {
			return ResponseEntity.ok(alteraCacador);
		}else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Cacador> deleteCacador (@PathVariable Long id) {
		boolean deleted = cacadorService.deleteCacador(id);
		if(deleted) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}else {
			return ResponseEntity.notFound().build();
		}
	}

}
