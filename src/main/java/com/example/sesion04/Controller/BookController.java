package com.example.sesion04.Controller;

import com.example.sesion04.Service.BookService;
import com.example.sesion04.model.Book;
import com.example.sesion04.model.DTO.BookRequest;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {
    @Autowired
   private BookService bookService;
    @GetMapping
    public ResponseEntity<List<Book>> getAllBook(){
        return new ResponseEntity<>(bookService.findAllBook(),HttpStatus.OK);
    }
    @PostMapping
    public ResponseEntity<?>createBook(@RequestBody BookRequest bookRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(bookService.addBook(bookRequest));
    }
    @GetMapping("/{id}")
    public ResponseEntity<?>getBookById(@PathVariable Long id) {
        Book book = bookService.findBookById(id);
        if (book != null) {
            return new ResponseEntity<>(book,HttpStatus.OK);

        }else{return new ResponseEntity<>("Không có sách có id này",HttpStatus.NOT_FOUND);}
    }

}
