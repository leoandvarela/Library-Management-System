package com.microservice.service;

import java.util.List;

import com.microservice.model.Livro;

public interface LivroServices {
    List<Livro> getAllLivros();
    void save(Livro livro);
    Livro getById(Long id);
    void deleteViaId(long id);
    List<Livro> searchLivros(String query);
}