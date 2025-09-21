package be.sandbox.poc_async_excel_reader.domain.books.repository;

import be.sandbox.poc_async_excel_reader.domain.books.entity.Book;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends Neo4jRepository<Book, Long> {

}
