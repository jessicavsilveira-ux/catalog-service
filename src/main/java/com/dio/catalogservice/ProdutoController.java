package com.dio.catalogservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class ProdutoController {

    @Autowired
    private ProdutoRepository repository;

    // Boas-vindas
    @GetMapping("/")
    public String home() {
        return "Catálogo de produtos disponível! Use /produtos para acessar os produtos.";
    }

    // Listar produtos
    @GetMapping("/produtos")
    public List<Produto> listar() {
        return repository.findAll();
    }

    // Criar produto
    @PostMapping("/produtos")
    public Produto criar(@RequestBody Produto produto) {
        return repository.save(produto);
    }
}