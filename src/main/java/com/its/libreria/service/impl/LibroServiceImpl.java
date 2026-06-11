package com.its.libreria.service.impl;

import com.its.libreria.entity.Libro;
import org.springframework.stereotype.Service;
import com.its.libreria.service.LibroService;

import java.util.ArrayList;
import java.util.List;

@Service
public class LibroServiceImpl implements LibroService {

    private List<Libro> libri = new ArrayList<>();

    public LibroServiceImpl() {

        Libro libro1 = new Libro();
        libro1.setId(1);
        libro1.setTitolo("Harry Potter e la Pietra Filosofale");
        libro1.setAutore("J.K. Rowling");
        libro1.setCodice("978-88310-206-02");
        libri.add(libro1);

        Libro libro2 = new Libro();
        libro2.setId(2);
        libro2.setTitolo("Harry Potter e la Camera dei Segreti");
        libro2.setAutore("J.K. Rowling");
        libro2.setCodice("978-88310-206-19");
        libri.add(libro2);

        Libro libro3 = new Libro();
        libro3.setId(3);
        libro3.setTitolo("Harry Potter e il Prigioniero di Azkaban");
        libro3.setAutore("J.K. Rowling");
        libro3.setCodice("978-88310-206-26");
        libri.add(libro3);

        Libro libro4 = new Libro();
        libro4.setId(4);
        libro4.setTitolo("Harry Potter e l'Ordine della Fenice");
        libro4.setAutore("J.K. Rowling");
        libro4.setCodice("978-88310-206-40");
        libri.add(libro4);

        Libro libro5 = new Libro();
        libro5.setId(5);
        libro5.setTitolo("Harry Potter e il Principe Mezzosangue");
        libro5.setAutore("J.K. Rowling");
        libro5.setCodice("978-88310-206-64");
        libri.add(libro5);

        Libro libro6 = new Libro();
        libro6.setId(6);
        libro6.setTitolo("Harry Potter e i Doni della Morte");
        libro6.setAutore("J.K. Rowling");
        libro6.setCodice("978-88310-206-71");
        libri.add(libro6);
    }

    @Override
    public List<Libro> getAll() {
        return libri;
    }

    @Override
    public String create(Libro libro) {
      for (Libro listaLibri : libri) {
          if (libro.getId() == listaLibri.getId()) {
              return "Impossibile registrare un libro con lo stesso ID";
          }
      }
libri.add(libro);

      return "Libro salvato correttamente";
}
}