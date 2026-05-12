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

import com.cacaFantasmas.entity.CasaAssombrada;
import com.cacaFantasmas.service.CasaAssombradaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/casaAssombrada")
public class CasaAssombradaController {
	
	private final CasaAssombradaService casaAssombradaService;
	
	public CasaAssombradaController (CasaAssombradaService casaAssombradaService) {
		this.casaAssombradaService = casaAssombradaService;
	}
	
	@GetMapping("/")
	public ResponseEntity<List<CasaAssombrada>> getAllCasaAssombrada() {
		List<CasaAssombrada> casasAssombradas = casaAssombradaService.getAllCasaAssombrada();
		return ResponseEntity.ok(casasAssombradas);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<CasaAssombrada> getCasaAssombradaById (@PathVariable Long id) {
		CasaAssombrada casaAssombrada = casaAssombradaService.getCasaAssombradaById(id);
		if (casaAssombrada !=null) {
			return ResponseEntity.ok(casaAssombrada);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PostMapping("/")
	public ResponseEntity<CasaAssombrada> criarCasaAssombrada(@RequestBody @Valid CasaAssombrada casaAssombrada) {
		CasaAssombrada criarCasaAssombrada = casaAssombradaService.saveCasaAssombrada(casaAssombrada);
		return ResponseEntity.status(HttpStatus.CREATED).body(criarCasaAssombrada);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<CasaAssombrada> alteraCasaAssombrada(@PathVariable Long id, @RequestBody @Valid CasaAssombrada casaAssombrada) {
		CasaAssombrada alteraCasaAssombrada = casaAssombradaService.alteraCasaAssombrada(id, casaAssombrada);
		if (alteraCasaAssombrada !=null) {
			return ResponseEntity.ok(alteraCasaAssombrada);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<CasaAssombrada> deleteCasaAssombrada (@PathVariable Long id) {
		boolean deleted = casaAssombradaService.deleteCasaAssombrada(id);
		if (deleted) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}


}
