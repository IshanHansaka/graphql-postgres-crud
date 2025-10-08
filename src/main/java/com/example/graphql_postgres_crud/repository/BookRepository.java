package com.example.graphql_postgres_crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.graphql_postgres_crud.model.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long>{

}
