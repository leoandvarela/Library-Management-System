package com.microservice.service;

import com.microservice.model.Livro;
import com.microservice.repository.LivroRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LivroServiceImpl
    implements LivroServices {
  
    @Autowired private LivroRepository livRepo;

    @Override public List<Livro> getAllLivros()
    {
        return livRepo.findAll();
    }

    @Override public void save(Livro livro)
    {
        livRepo.save(livro);
    }

    @Override public Livro getById(Long id)
    {
        Optional<Livro> optional = livRepo.findById(id);
        Livro livro = null;
        if (optional.isPresent())
            livro = optional.get();
        else
            throw new RuntimeException(
                "Livro naõ encontrado: " + id);
        return livro;
    }

    @Override public void deleteViaId(long id)
    {
        livRepo.deleteById(id);
    }
    
    @Override
    public List<Livro> searchLivros(String query) {
        if (query == null || query.trim().isEmpty()) {
            return livRepo.findAll();
        }
        return livRepo.findByTituloContainingIgnoreCaseOrDiretorContainingIgnoreCase(query, query);
    }
}