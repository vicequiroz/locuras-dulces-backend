package com.vicequiroz.backend_locurasdulces.repositories;

import com.vicequiroz.backend_locurasdulces.entities.Categoria;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepositories extends CrudRepository<Categoria, Long> {
}
