package be.sandbox.poc_async_excel_reader.domain.books.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.neo4j.core.schema.Node;

@Node("Book")
public class Book {

    @Id
    private Long id;
}
