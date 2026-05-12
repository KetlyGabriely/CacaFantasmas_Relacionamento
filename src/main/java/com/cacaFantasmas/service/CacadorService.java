package com.cacaFantasmas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cacaFantasmas.entity.Cacador;
import com.cacaFantasmas.repository.CacadorRepository;

@Service
public class CacadorService {
	
	private final CacadorRepository cacadorRepository;

	public CacadorService(CacadorRepository cacadorRepository) {
		this.cacadorRepository = cacadorRepository;
	}

	public Cacador saveCacador(Cacador cacador) {
		return cacadorRepository.save(cacador);
	}

	public Cacador getCacadorById(Long id) {
		Optional<Cacador> Cacador = cacadorRepository.findById(id);
		return Cacador.orElse(null);
	}

	public List<Cacador> getAllCacador() {
		return cacadorRepository.findAll();
	}

	public Cacador alteraCacador(Long id, Cacador alteraCacador) {
		Optional<Cacador> existeCacador = cacadorRepository.findById(id);

		if (existeCacador.isPresent()) {
			alteraCacador.setId(id);
			return cacadorRepository.save(alteraCacador);
		} 
		else {
			return null;
		}
	}

	public boolean deleteCacador(Long id) {
		Optional<Cacador> existeCacador = cacadorRepository.findById(id);

		if (existeCacador.isPresent()) {
			cacadorRepository.deleteById(id);
			return true;
		} 
		else {
			return false;
		}
	}
}
