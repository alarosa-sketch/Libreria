package com.its.libreria.service;

import com.its.libreria.entity.Libro;
import java.util.List;

public interface LibroService {

    List<Libro> getAll();

    String create(Libro libro);
}