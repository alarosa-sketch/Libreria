package com.its.libreria.controller;

import com.its.libreria.entity.Libro;
import com.its.libreria.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/libro")
public class LibroController {

    @Autowired
    private LibroService libroService;

    @GetMapping("/elenco")
    public List<Libro> getAll() {
        return libroService.getAll();
    }

    @PostMapping("/salva-libro")
    public String create(@RequestBody Libro libro) {
        return libroService.create(libro);
    }
}