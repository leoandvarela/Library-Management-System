package com.microservice.service;

import java.util.List;

import com.microservice.model.Analise;

public interface AnaliseServices {
	List<Analise> getAllAnalises();
    void save(Analise analise);
    Analise getById(Long id);
    void deleteViaId(long id);
}
