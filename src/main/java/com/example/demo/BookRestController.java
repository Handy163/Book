package com.example.demo;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLOutput;

@Slf4j
@RestController
public class BookRestController {
    // SOLID
    // S -> Single Responsability
    // O -> Open Closed
    // L -> Substitution de Liskov
    // I -> Interface Segregation
    // D -> Dependency Inversion

    //Get -> Lecture
    //Post -> Création - Écriture (Persistence DB)
    //Put -> Update - Modification (Persistence DB)
    //Delete -> Suppréssion (Persistence DB)

    private final BookService bookService;

    public BookRestController (BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/book")
    public String get(@RequestParam String bookName, @RequestParam Integer bookPages){

        log.info(bookName);
//        log.info(bookPages.toString());
        log.info(String.valueOf(bookPages));

        String response = bookService.createBook(bookName, bookPages);

        return response;
    }
}
