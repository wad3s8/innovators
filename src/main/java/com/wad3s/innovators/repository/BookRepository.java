package com.wad3s.innovators.repository;

import com.wad3s.innovators.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}

