package com.barella.livro.controllers;

import com.barella.livro.models.livroModel;
import com.barella.livro.repositories.livroRepository;
import com.barella.livro.services.livroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.security.PublicKey;
import java.util.List;

@RestController
@RequestMapping("/livros")
public class livroController {

    @Autowired
    private livroService livroService;

    @GetMapping //LISTAR TODOS OS LIVROS
    public ResponseEntity<List<livroModel>> listar() {
        List<livroModel> livros = livroService.listar();
        return ResponseEntity.ok().body(livros);
    }

    @GetMapping("/{id}") //BUSCAR POR ID
    public ResponseEntity<livroModel> buscarPorId(@PathVariable long id) {
        livroModel livro = livroService.buscarPorId(id);
        return ResponseEntity.ok().body(livro);
    }

    @PostMapping
    public ResponseEntity<livroModel> salvar(@RequestBody livroModel livroModel) {
        livroModel novoLivro =  livroService.salvar(livroModel);
        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(livroModel.getId())
                .toUri();
        return ResponseEntity.created(uri).body(novoLivro);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable long id) {
        livroService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
