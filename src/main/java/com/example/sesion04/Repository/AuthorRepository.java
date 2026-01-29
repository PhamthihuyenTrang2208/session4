package com.example.sesion04.Repository;

import com.example.sesion04.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository <Author, Long>{
}
