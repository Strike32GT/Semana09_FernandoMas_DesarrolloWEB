package com.example.clase09springboot.modelo.daos;

import com.example.clase09springboot.modelo.documents.Curso;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CursoRepository extends MongoRepository<Curso,Integer> {
}
