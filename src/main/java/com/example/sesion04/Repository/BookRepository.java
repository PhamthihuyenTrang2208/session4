package com.example.sesion04.Repository;

import com.example.sesion04.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository <Book, Long>{
}
