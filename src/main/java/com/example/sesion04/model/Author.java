package com.example.sesion04.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name="author")
public class Author {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    @Column(name="name",nullable=false,length=100)
    private String name;
    private String email;
    @JsonIgnore
    @OneToMany(
            mappedBy="author",
            cascade=CascadeType.ALL,
            orphanRemoval=true
    )
private List<Book> books;


}
