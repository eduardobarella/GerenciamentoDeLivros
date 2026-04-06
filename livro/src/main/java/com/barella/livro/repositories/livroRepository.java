package com.barella.livro.repositories;

import com.barella.livro.models.livroModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface livroRepository extends JpaRepository<livroModel, Long> {
}
