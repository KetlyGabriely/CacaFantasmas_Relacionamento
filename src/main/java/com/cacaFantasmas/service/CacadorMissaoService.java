package com.cacaFantasmas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cacaFantasmas.entity.CacadorMissao;
import com.cacaFantasmas.repository.CacadorMissaoRepository;

@Service
public class CacadorMissaoService {
	
	private final CacadorMissaoRepository cacadorMissaoRepository;

	public CacadorMissaoService(CacadorMissaoRepository cacadorMissaoRepository) {
		this.cacadorMissaoRepository = cacadorMissaoRepository;
	}

	public CacadorMissao saveCacadorMissao(CacadorMissao cacadorMissao) {
		return cacadorMissaoRepository.save(cacadorMissao);
	}

	public CacadorMissao getCacadorMissaoById(Long id) {
		return cacadorMissaoRepository.findById(id).orElse(null);
	}

	public List<CacadorMissao> getAllCacadorMissao() {
		return cacadorMissaoRepository.findAll();
	}

	public CacadorMissao alteraCacadorMissao(Long id, CacadorMissao alteraCacadorMissao) {
		Optional<CacadorMissao> existe = cacadorMissaoRepository.findById(id);

		if (existe.isPresent()) {
			alteraCacadorMissao.setId(id);
			return cacadorMissaoRepository.save(alteraCacadorMissao);
		} 
		else {
			return null;
		}
	}

	public boolean deleteCacadorMissao(Long id) {
		Optional<CacadorMissao> existe = cacadorMissaoRepository.findById(id);

		if (existe.isPresent()) {
			cacadorMissaoRepository.deleteById(id);
			return true;
		} 
		else {
			return false;
		}
	}

}
