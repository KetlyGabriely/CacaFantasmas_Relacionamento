package com.cacaFantasmas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cacaFantasmas.entity.Pessoa;
import com.cacaFantasmas.repository.PessoaRepository;

@Service
public class PessoaService {
	private final PessoaRepository pessoaRepository;
	
	public PessoaService(PessoaRepository pessoaRepository) {
		this.pessoaRepository = pessoaRepository;
	}
	
	public Pessoa savePessoa (Pessoa pessoa) {
		return pessoaRepository.save(pessoa);
	}
	
	public Pessoa getPessoaById(Long id) {
		Optional<Pessoa> Pessoa = pessoaRepository.findById(id);
		return Pessoa.orElse(null);
	}
	
	public List<Pessoa> getAllPessoa() {
		return pessoaRepository.findAll();
	}
	
	public Pessoa alteraPessoa (Long id, Pessoa alteraPessoa) {
		Optional<Pessoa> existePessoa = pessoaRepository.findById(id);
		if (existePessoa.isPresent()) {
			alteraPessoa.setId(id);
			return pessoaRepository.save(alteraPessoa);
		}
		else {
			return null;
		}
	}
	
	public boolean deletePessoa (Long id) {
		Optional<Pessoa> existePessoa = pessoaRepository.findById(id);
		if(existePessoa.isPresent()) {
			pessoaRepository.deleteById(id);
			return true;
		}
		else {
			return false;
		}
	}

}
