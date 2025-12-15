package com.example.library_book_service.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "books")
@Getter
@Setter
public class Book {
    @Column
    private Long id;
    private String title;
    private String author;
    private String isbn;
    private String category;
    private boolean available;
    private int totalCopies;
    private int availableCopies;
}
