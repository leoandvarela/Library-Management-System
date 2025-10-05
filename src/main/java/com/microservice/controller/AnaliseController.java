package com.microservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.microservice.model.Analise;
import com.microservice.model.Livro;
import com.microservice.service.AnaliseServiceImpl;
import com.microservice.service.LivroServiceImpl;

@Controller
public class AnaliseController {

    
	
	@Autowired
    private AnaliseServiceImpl analiseServiceImpl;
    
    @Autowired
    private LivroServiceImpl livroServiceImpl;

    @GetMapping("/verAnalise")
    public String viewAnalise(Model model) {
        model.addAttribute("allemplist", analiseServiceImpl.getAllAnalises());
        return "index-analise";
    }

    @GetMapping("/adicionarAnalise")
    public String adicionarAnalise(Model model) {
        Analise analise = new Analise();
        model.addAttribute("analise", analise);
        model.addAttribute("livros", livroServiceImpl.getAllLivros()); 
        return "inserir-analise";
    }
    
    @PostMapping("/salvarAnalise")
    public String salvarAnalise(@ModelAttribute("analise") Analise analise) {
    	analiseServiceImpl.save(analise);
        return "redirect:/";
    }

    @GetMapping("/mostrarAnaliseAtualizado/{id}")
    public String atualizarAnalise(@PathVariable(value = "id") long id, Model model) {
        Analise analise = analiseServiceImpl.getById(id);
        List<Livro> livros = livroServiceImpl.getAllLivros();
        model.addAttribute("analise", analise);
        model.addAttribute("livros", livros);
        return "update-analise";
    }

    @GetMapping("/deletarAnalise/{id}")
    public String deletetarAnalise(@PathVariable(value = "id") long id) {
    	analiseServiceImpl.deleteViaId(id);
        return "redirect:/";

    }
}