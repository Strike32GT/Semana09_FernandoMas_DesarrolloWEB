package com.example.clase09springboot.servicios;

import com.example.clase09springboot.modelo.daos.CursoRepository;
import com.example.clase09springboot.modelo.documents.Curso;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CursoServiceImpl implements CursoService{

    @Autowired
    private CursoRepository dao;

    @Override
    public void grabar(Curso curso){
        if(curso.getId()==null){
            List<Curso> cursos=dao.findAll();
            int nuevoId=cursos.isEmpty()?1:
                    cursos.stream().mapToInt(Curso::getId).max().getAsInt()+1;
            curso.setId(nuevoId);
        }
        dao.save(curso);}

    @Override
    public void eliminar(Integer id){dao.deleteById(id);}

    @Override
    @Transactional(readOnly = true)
    public Curso buscar(Integer id){return dao.findById(id).orElse(null);}

    @Override
    @Transactional(readOnly = true)
    public List<Curso> listar(){return (List<Curso>)dao.findAll();}
}
