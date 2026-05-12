package com.cacaFantasmas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cacaFantasmas.entity.CasaAssombrada;
import com.cacaFantasmas.repository.CasaAssombradaRepository;

@Service
public class CasaAssombradaService {
	
	private final CasaAssombradaRepository casaAssombradaRepository;
	
	public CasaAssombradaService(CasaAssombradaRepository casaAssombradaRepository) {
		this.casaAssombradaRepository = casaAssombradaRepository;
	}

	public CasaAssombrada saveCasaAssombrada (CasaAssombrada casaAssombrada) {
		return casaAssombradaRepository.save(casaAssombrada);
	}
	
	public CasaAssombrada getCasaAssombradaById(Long id) {
		Optional<CasaAssombrada> CasaAssombrada = casaAssombradaRepository.findById(id);
		return CasaAssombrada.orElse(null);
	}

	public List<CasaAssombrada> getAllCasaAssombrada() {
		return casaAssombradaRepository.findAll();
	}

	public CasaAssombrada alteraCasaAssombrada (Long id,CasaAssombrada alterarCasaAssombrada) {
		Optional<CasaAssombrada> existeCasaAssombrada = casaAssombradaRepository.findById(id);
		if (existeCasaAssombrada.isPresent()) {
			alterarCasaAssombrada.setId(id);
			return casaAssombradaRepository.save(alterarCasaAssombrada);
		}
		else {
			return null;
		}
	}
	
	public boolean deleteCasaAssombrada(Long id) {
		Optional<CasaAssombrada>existeCasaAssombrada = casaAssombradaRepository.findById(id);
		if (existeCasaAssombrada.isPresent()) {
			casaAssombradaRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}


}
