package com.cacaFantasmas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cacaFantasmas.entity.Missao;
import com.cacaFantasmas.repository.MissaoRepository;

@Service
public class MissaoService {
	
	private final MissaoRepository missaoRepository;
	
	public MissaoService(MissaoRepository missaoRepository) {
		this.missaoRepository = missaoRepository;
	}
	
	public Missao saveMissao (Missao missao) {
		return missaoRepository.save(missao);
	}
	
	public Missao getMissaoById (Long id) {
		Optional<Missao> Missao = missaoRepository.findById(id);
		return Missao.orElse(null);
	}
	
	public List<Missao> getAllMissao() {
		return missaoRepository.findAll();
	}
	
	public Missao alteraMissao (Long id, Missao alteraMissao) {
		Optional<Missao> existeMissao = missaoRepository.findById(id);
		if (existeMissao.isPresent()) {
			alteraMissao.setId(id);
			return missaoRepository.save(alteraMissao);
		} 
		else {
			return null;
		}
	}
	
	public boolean deleteMissao (Long id) {
		Optional<Missao> existeMissao = missaoRepository.findById(id);
		if (existeMissao.isPresent()) {
			missaoRepository.deleteById(id);
			return true;
		} 
		else {
			return false;
		}
	}

}
