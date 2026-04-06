package com.barella.livro.services;

import com.barella.livro.models.livroModel;
import com.barella.livro.repositories.livroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class livroService {
    @Autowired
    private livroRepository livroRepository;

    //POST
    public livroModel salvar(livroModel livroModel) {
        return livroRepository.save(livroModel);
    }
    //GET - LISTAR TODOS OS LIVROS
    public List<livroModel> listar() {
        return livroRepository.findAll();
    }
    //GET - BUSCAR POR ID
    public livroModel buscarPorId(Long id) {
        return livroRepository.findById(id).orElseThrow();
    }
    //DELETE
    public void deletar(long id) {
        livroRepository.deleteById(id);
    }
}
