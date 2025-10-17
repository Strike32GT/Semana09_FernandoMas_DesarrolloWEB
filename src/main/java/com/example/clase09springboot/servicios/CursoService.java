package com.example.clase09springboot.servicios;

import com.example.clase09springboot.modelo.documents.Curso;

import java.util.List;

public interface CursoService {
    public List<Curso> listar();
    public void grabar(Curso curso);
    public Curso buscar(Integer id);
    public void eliminar(Integer id);
}
