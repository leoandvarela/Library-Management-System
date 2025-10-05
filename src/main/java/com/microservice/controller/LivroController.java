package com.microservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.microservice.model.Livro;
import com.microservice.service.LivroServiceImpl;


@Controller
public class LivroController {

    @Autowired
    private LivroServiceImpl livroServiceImpl;
    

    @GetMapping("/")
    public String viewHomePage(Model model, 
    	@RequestParam(value = "q", required = false) String query) {
        
        List<Livro> listaDeLivros;
        
        if (query != null && !query.trim().isEmpty()) {
            listaDeLivros = livroServiceImpl.searchLivros(query);
            model.addAttribute("searchQuery", query);
        } else {
            listaDeLivros = livroServiceImpl.getAllLivros();
        }
        
        model.addAttribute("allemplist", listaDeLivros);
        return "index";
    }

    @GetMapping("/adicionarLivro")
    public String adicionarLivro(Model model) {
        Livro livro = new Livro();
        model.addAttribute("livro", livro);
        return "inserir-livro";
    }

    @PostMapping("/salvar")
    public String salvarLivro(@ModelAttribute("livro") Livro livro) {
    	livroServiceImpl.save(livro);
        return "redirect:/";
    }

    @GetMapping("/mostrarFormAtualizado/{id}")
    public String atualizarLivro(@PathVariable(value = "id") long id, Model model) {
        Livro livro = livroServiceImpl.getById(id);
        model.addAttribute("livro", livro);
        return "update-livro";
    }

    @GetMapping("/deletarLivro/{id}")
    public String deletetarLivro(@PathVariable(value = "id") long id) {
    	livroServiceImpl.deleteViaId(id);
        return "redirect:/";

    }
}