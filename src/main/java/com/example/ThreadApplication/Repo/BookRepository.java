package com.example.ThreadApplication.Repo;

import com.example.ThreadApplication.Model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book,Long> {
}
