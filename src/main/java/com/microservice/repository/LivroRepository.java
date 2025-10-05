package com.microservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.microservice.model.Livro;

@Repository
public interface LivroRepository extends JpaRepository<Livro,Long> {
	List<Livro> findByTituloContainingIgnoreCaseOrDiretorContainingIgnoreCase(String titulo, String diretor);
}