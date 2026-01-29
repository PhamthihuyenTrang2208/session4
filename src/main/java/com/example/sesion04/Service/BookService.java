package com.example.sesion04.Service;

import com.example.sesion04.Repository.AuthorRepository;
import com.example.sesion04.Repository.BookRepository;
import com.example.sesion04.model.Author;
import com.example.sesion04.model.Book;
import com.example.sesion04.model.DTO.BookRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private AuthorRepository authorRepository;
    public ResponseEntity<?> addBook(BookRequest bookRequest) {
        Author author = authorRepository.findById(bookRequest.getAuthorId()).orElse(null);
        if (author == null) {
            return new ResponseEntity<>("Tác giả không tồn tại.",HttpStatus.BAD_REQUEST);

        } else {
            Book book=new Book();
            book.setAuthor(author);
            book.setTitle(bookRequest.getTitle());
            book.setPrice(bookRequest.getPrice());
            return new ResponseEntity<>(bookRepository.save(book), HttpStatus.CREATED);


        }
    }
    public List<Book>findAllBook(){
        return bookRepository.findAll();
    }
    public Book findBookById(Long id){
        return bookRepository.findById(id).orElse(null);
    }
}
