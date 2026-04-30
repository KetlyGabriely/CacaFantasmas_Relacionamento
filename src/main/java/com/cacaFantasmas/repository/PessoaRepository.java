package com.cacaFantasmas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cacaFantasmas.entity.Pessoa;

public interface PessoaRepository extends JpaRepository<Pessoa, Long>{

}
