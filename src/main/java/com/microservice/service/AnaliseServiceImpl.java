package com.microservice.service;

import com.microservice.model.Analise;
import com.microservice.repository.AnaliseRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AnaliseServiceImpl
    implements AnaliseServices {
  
    @Autowired private AnaliseRepository analRepo;

    @Override public List<Analise> getAllAnalises()
    {
        return analRepo.findAll();
    }

    @Override public void save(Analise analise)
    {
        analRepo.save(analise);
    }

    @Override public Analise getById(Long id)
    {
        Optional<Analise> optional = analRepo.findById(id);
        Analise analise = null;
        if (optional.isPresent())
            analise = optional.get();
        else
            throw new RuntimeException(
                "Análise naõ encontrada: " + id);
        return analise;
    }

    @Override public void deleteViaId(long id)
    {
        analRepo.deleteById(id);
    }
}
